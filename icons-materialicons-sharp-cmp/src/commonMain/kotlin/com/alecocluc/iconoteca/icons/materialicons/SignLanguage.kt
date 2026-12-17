package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.SignLanguage: ImageVector
    get() {
        if (_SignLanguage != null) {
            return _SignLanguage!!
        }
        _SignLanguage = ImageVector.Builder(
            name = "SignLanguage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.49f, 13f)
                lineToRelative(-1.39f, -2.7f)
                lineTo(12.49f, 9f)
                lineTo(19f, 15.2f)
                verticalLineTo(24f)
                horizontalLineTo(4.5f)
                verticalLineToRelative(-2f)
                horizontalLineTo(10f)
                verticalLineToRelative(-1f)
                horizontalLineTo(3f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(7f)
                verticalLineToRelative(-1f)
                horizontalLineTo(2f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-1f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(8.99f)
                close()
                moveToRelative(-0.71f, -5.88f)
                curveToRelative(-0.84f, 0.4f, -1.17f, 0.62f, -1.63f, 1.19f)
                lineTo(6.76f, 4.74f)
                lineToRelative(1.45f, -1.38f)
                lineToRelative(3.57f, 3.76f)
                close()
                moveTo(9.64f, 9.21f)
                arcToRelative(3.46f, 3.46f, 0f, false, false, -0.2f, 1.79f)
                horizontalLineToRelative(-0.86f)
                lineTo(5.62f, 7.89f)
                lineToRelative(1.45f, -1.38f)
                lineToRelative(2.57f, 2.7f)
                close()
                moveToRelative(12.34f, 3.13f)
                lineTo(22f, 3.35f)
                lineToRelative(-1.9f, -0.1f)
                lineToRelative(-1f, 2.86f)
                lineTo(13.3f, 0f)
                lineToRelative(-1.45f, 1.38f)
                lineToRelative(4.09f, 4.3f)
                lineToRelative(-0.73f, 0.69f)
                lineTo(9.74f, 0.64f)
                lineTo(8.3f, 2f)
                lineToRelative(3.36f, 3.53f)
                lineToRelative(1.06f, 1.11f)
                lineToRelative(2.65f, 2.33f)
                lineToRelative(5.08f, 4.83f)
                lineToRelative(1.53f, -1.46f)
                close()
            }
        }.build()
        return _SignLanguage!!
    }

@Suppress("ObjectPropertyName")
private var _SignLanguage: ImageVector? = null
