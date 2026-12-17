package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CloudArrowUp: ImageVector
    get() {
        if (_CloudArrowUp != null) {
            return _CloudArrowUp!!
        }
        _CloudArrowUp = ImageVector.Builder(
            name = "CloudArrowUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(252f, 128f)
                arcToRelative(91.18f, 91.18f, 0f, false, true, -18.41f, 55.21f)
                arcToRelative(12f, 12f, 0f, false, true, -19.18f, -14.42f)
                arcTo(68f, 68f, 0f, true, false, 92f, 128f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                arcToRelative(91.7f, 91.7f, 0f, false, true, 2.19f, -20f)
                arcTo(44f, 44f, 0f, false, false, 72f, 196f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(72f)
                arcTo(68f, 68f, 0f, true, true, 79f, 84.37f)
                arcTo(92f, 92f, 0f, false, true, 252f, 128f)
                close()
                moveToRelative(-91.51f, -8.49f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-32f, 32f)
                arcToRelative(12f, 12f, 0f, true, false, 17f, 17f)
                lineTo(140f, 157f)
                verticalLineToRelative(51f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(157f)
                lineToRelative(11.51f, 11.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                close()
            }
        }.build()
        return _CloudArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _CloudArrowUp: ImageVector? = null
