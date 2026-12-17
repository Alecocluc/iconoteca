package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Airfrance: ImageVector
    get() {
        if (_Airfrance != null) {
            return _Airfrance!!
        }
        _Airfrance = ImageVector.Builder(
            name = "Airfrance",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.776f, 3.9f)
                lineTo(5.184f, 16.332f)
                curveTo(4.051f, 17.969f, 2.208f, 19.548f, 0f, 19.721f)
                verticalLineToRelative(0.379f)
                horizontalLineToRelative(9.552f)
                curveToRelative(2.544f, 0f, 4.397f, -1.656f, 5.616f, -3.48f)
                lineTo(24f, 3.9f)
                close()
            }
        }.build()
        return _Airfrance!!
    }

@Suppress("ObjectPropertyName")
private var _Airfrance: ImageVector? = null
