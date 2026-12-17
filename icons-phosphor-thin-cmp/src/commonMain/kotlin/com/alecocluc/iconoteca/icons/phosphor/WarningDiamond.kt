package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.WarningDiamond: ImageVector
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
                moveTo(124f, 136f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(4f, 28f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 128f, 164f)
                close()
                moveToRelative(108f, -36f)
                arcToRelative(11.87f, 11.87f, 0f, false, true, -3.5f, 8.45f)
                lineToRelative(-96.05f, 96.06f)
                arcToRelative(12f, 12f, 0f, false, true, -16.9f, 0f)
                horizontalLineToRelative(0f)
                lineToRelative(-96f, -96.06f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -16.9f)
                lineToRelative(96.05f, -96.06f)
                arcToRelative(12f, 12f, 0f, false, true, 16.9f, 0f)
                lineToRelative(96.05f, 96.06f)
                arcTo(11.87f, 11.87f, 0f, false, true, 236f, 128f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(3.9f, 3.9f, 0f, false, false, -1.16f, -2.79f)
                lineTo(130.79f, 29.15f)
                arcToRelative(4f, 4f, 0f, false, false, -5.58f, 0f)
                lineToRelative(-96f, 96.06f)
                arcToRelative(3.94f, 3.94f, 0f, false, false, 0f, 5.58f)
                lineToRelative(96.05f, 96.06f)
                arcToRelative(4f, 4f, 0f, false, false, 5.58f, 0f)
                lineToRelative(96.05f, -96.06f)
                arcTo(3.9f, 3.9f, 0f, false, false, 228f, 128f)
                close()
            }
        }.build()
        return _WarningDiamond!!
    }

@Suppress("ObjectPropertyName")
private var _WarningDiamond: ImageVector? = null
