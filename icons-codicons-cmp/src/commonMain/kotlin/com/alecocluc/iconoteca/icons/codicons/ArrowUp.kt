package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.ArrowUp: ImageVector
    get() {
        if (_ArrowUp != null) {
            return _ArrowUp!!
        }
        _ArrowUp = ImageVector.Builder(
            name = "ArrowUp",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.854f, 7.14576f)
                lineTo(8.85401f, 2.14576f)
                curveTo(8.65901f, 1.95076f, 8.34201f, 1.95076f, 8.14701f, 2.14576f)
                lineTo(3.14601f, 7.14576f)
                curveTo(2.95101f, 7.34076f, 2.95101f, 7.65776f, 3.14601f, 7.85276f)
                curveTo(3.34101f, 8.04776f, 3.65801f, 8.04776f, 3.85301f, 7.85276f)
                lineTo(7.99901f, 3.70676f)
                verticalLineTo(13.4998f)
                curveTo(7.99901f, 13.7758f, 8.22301f, 13.9998f, 8.49901f, 13.9998f)
                curveTo(8.77501f, 13.9998f, 8.99901f, 13.7758f, 8.99901f, 13.4998f)
                verticalLineTo(3.70676f)
                lineTo(13.145f, 7.85276f)
                curveTo(13.243f, 7.95076f, 13.371f, 7.99876f, 13.499f, 7.99876f)
                curveTo(13.627f, 7.99876f, 13.755f, 7.94976f, 13.853f, 7.85276f)
                curveTo(14.048f, 7.65776f, 14.048f, 7.34076f, 13.853f, 7.14576f)
                horizontalLineTo(13.854f)
                close()
            }
        }.build()
        return _ArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUp: ImageVector? = null
