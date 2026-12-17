package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.WarningDiamond: ImageVector
    get() {
        if (_WarningDiamond != null) {
            return _WarningDiamond!!
        }
        _WarningDiamond = ImageVector.Builder(
            name = "WarningDiamond",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 68f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(52f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, true, 128f, 68f)
                close()
                moveToRelative(0f, 88f)
                arcToRelative(16f, 16f, 0f, true, false, 16f, 16f)
                arcTo(16f, 16f, 0f, false, false, 128f, 156f)
                close()
                moveToRelative(116f, -28f)
                arcToRelative(19.86f, 19.86f, 0f, false, true, -5.84f, 14.11f)
                lineToRelative(-96f, 96.06f)
                arcToRelative(20f, 20f, 0f, false, true, -28.21f, 0f)
                horizontalLineToRelative(0f)
                lineToRelative(-96f, -96.06f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, -28.22f)
                lineToRelative(96.05f, -96.06f)
                arcToRelative(20f, 20f, 0f, false, true, 28.21f, 0f)
                lineToRelative(96.06f, 96.06f)
                arcTo(19.86f, 19.86f, 0f, false, true, 244f, 128f)
                close()
                moveToRelative(-25.68f, 0f)
                lineTo(128f, 37.67f)
                lineTo(37.68f, 128f)
                lineTo(128f, 218.33f)
                close()
            }
        }.build()
        return _WarningDiamond!!
    }

@Suppress("ObjectPropertyName")
private var _WarningDiamond: ImageVector? = null
