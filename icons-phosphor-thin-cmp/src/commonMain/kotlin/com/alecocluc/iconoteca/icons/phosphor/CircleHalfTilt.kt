package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CircleHalfTilt: ImageVector
    get() {
        if (_CircleHalfTilt != null) {
            return _CircleHalfTilt!!
        }
        _CircleHalfTilt = ImageVector.Builder(
            name = "CircleHalfTilt",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(198.71f, 57.29f)
                arcTo(100f, 100f, 0f, true, false, 57.29f, 198.71f)
                arcTo(100f, 100f, 0f, true, false, 198.71f, 57.29f)
                close()
                moveTo(188f, 197.72f)
                arcToRelative(91.35f, 91.35f, 0f, false, true, -24f, 15f)
                verticalLineToRelative(-115f)
                lineToRelative(24f, -24f)
                close()
                moveToRelative(-88f, -36.06f)
                lineToRelative(24f, -24f)
                verticalLineTo(219.9f)
                arcToRelative(91.91f, 91.91f, 0f, false, true, -24f, -4.24f)
                close()
                moveToRelative(-8f, 51f)
                arcToRelative(91.69f, 91.69f, 0f, false, true, -26.15f, -16.89f)
                lineTo(92f, 169.66f)
                close()
                moveToRelative(40f, -83f)
                lineToRelative(24f, -24f)
                verticalLineToRelative(110f)
                arcToRelative(91.76f, 91.76f, 0f, false, true, -24f, 4.24f)
                close()
                moveTo(36f, 128f)
                arcTo(92f, 92f, 0f, false, true, 190.16f, 60.19f)
                lineToRelative(-130f, 130f)
                arcTo(91.34f, 91.34f, 0f, false, true, 36f, 128f)
                close()
                moveToRelative(160f, 62f)
                verticalLineTo(66f)
                arcTo(92f, 92f, 0f, false, true, 196f, 190f)
                close()
            }
        }.build()
        return _CircleHalfTilt!!
    }

@Suppress("ObjectPropertyName")
private var _CircleHalfTilt: ImageVector? = null
