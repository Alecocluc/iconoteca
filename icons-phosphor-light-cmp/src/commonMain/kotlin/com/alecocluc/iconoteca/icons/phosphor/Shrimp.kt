package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Shrimp: ImageVector
    get() {
        if (_Shrimp != null) {
            return _Shrimp!!
        }
        _Shrimp = ImageVector.Builder(
            name = "Shrimp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(138f, 116f)
                arcToRelative(10f, 10f, 0f, true, true, 10f, 10f)
                arcTo(10f, 10f, 0f, false, true, 138f, 116f)
                close()
                moveToRelative(83.9f, -32f)
                arcTo(78.1f, 78.1f, 0f, false, true, 144f, 158f)
                horizontalLineTo(112f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, 28f)
                horizontalLineToRelative(56f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(118f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(34f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(96f)
                arcTo(78f, 78f, 0f, false, true, 96f, 74f)
                horizontalLineTo(212f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -28f)
                horizontalLineTo(128f)
                arcToRelative(22f, 22f, 0f, false, true, -22f, -22f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                arcToRelative(10f, 10f, 0f, false, false, 10f, 10f)
                horizontalLineToRelative(84f)
                arcToRelative(26f, 26f, 0f, false, true, 9.9f, 50f)
                close()
                moveTo(50.65f, 199.88f)
                lineToRelative(35.48f, -25.34f)
                arcTo(23.74f, 23.74f, 0f, false, true, 86f, 172f)
                arcToRelative(25.92f, 25.92f, 0f, false, true, 1.46f, -8.57f)
                lineTo(31.51f, 138f)
                arcToRelative(65.8f, 65.8f, 0f, false, false, 19.14f, 61.88f)
                close()
                moveTo(90.3f, 186.3f)
                lineTo(60.49f, 207.59f)
                arcTo(65.56f, 65.56f, 0f, false, false, 96f, 218f)
                horizontalLineToRelative(10f)
                verticalLineTo(197.29f)
                arcTo(26.05f, 26.05f, 0f, false, true, 90.3f, 186.3f)
                close()
                moveTo(106f, 146.71f)
                verticalLineTo(86f)
                horizontalLineTo(96f)
                arcToRelative(66.1f, 66.1f, 0f, false, false, -60.86f, 40.47f)
                lineTo(94f, 153.24f)
                arcTo(25.86f, 25.86f, 0f, false, true, 106f, 146.71f)
                close()
                moveTo(209.73f, 86f)
                horizontalLineTo(118f)
                verticalLineToRelative(60f)
                horizontalLineToRelative(26f)
                arcTo(66.09f, 66.09f, 0f, false, false, 209.73f, 86f)
                close()
            }
        }.build()
        return _Shrimp!!
    }

@Suppress("ObjectPropertyName")
private var _Shrimp: ImageVector? = null
