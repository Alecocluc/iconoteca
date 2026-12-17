package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.WarningDiamond: ImageVector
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
                moveTo(235.33f, 116.72f)
                lineTo(139.28f, 20.66f)
                arcToRelative(16f, 16f, 0f, false, false, -22.56f, 0f)
                lineToRelative(-96f, 96.06f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, 22.56f)
                lineToRelative(96.05f, 96.06f)
                horizontalLineToRelative(0f)
                arcToRelative(16f, 16f, 0f, false, false, 22.56f, 0f)
                lineToRelative(96.05f, -96.06f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, -22.56f)
                close()
                moveTo(120f, 80f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(8f, 104f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 184f)
                close()
            }
        }.build()
        return _WarningDiamond!!
    }

@Suppress("ObjectPropertyName")
private var _WarningDiamond: ImageVector? = null
