package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Rarible: ImageVector
    get() {
        if (_Rarible != null) {
            return _Rarible!!
        }
        _Rarible = ImageVector.Builder(
            name = "Rarible",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.8f, 0f)
                arcTo(4.79f, 4.79f, 0f, false, false, 0f, 4.8f)
                verticalLineToRelative(14.4f)
                arcTo(4.79f, 4.79f, 0f, false, false, 4.8f, 24f)
                horizontalLineToRelative(14.4f)
                arcToRelative(4.79f, 4.79f, 0f, false, false, 4.8f, -4.8f)
                verticalLineTo(4.8f)
                arcTo(4.79f, 4.79f, 0f, false, false, 19.2f, 0f)
                close()
                moveToRelative(1.32f, 7.68f)
                horizontalLineToRelative(8.202f)
                curveToRelative(2.06f, 0f, 3.666f, 0.44f, 3.666f, 2.334f)
                curveToRelative(0f, 1.137f, -0.671f, 1.702f, -1.427f, 1.898f)
                curveToRelative(0.904f, 0.268f, 1.558f, 1f, 1.558f, 2.16f)
                verticalLineToRelative(2.131f)
                horizontalLineToRelative(-3.451f)
                verticalLineTo(14.18f)
                curveToRelative(0f, -0.62f, -0.37f, -0.87f, -1f, -0.87f)
                horizontalLineTo(9.572f)
                verticalLineToRelative(2.893f)
                horizontalLineTo(6.12f)
                close()
                moveToRelative(3.452f, 2.5f)
                verticalLineToRelative(0.834f)
                horizontalLineToRelative(4.155f)
                curveToRelative(0.452f, 0f, 0.726f, -0.06f, 0.726f, -0.416f)
                curveToRelative(0f, -0.358f, -0.274f, -0.418f, -0.726f, -0.418f)
                close()
            }
        }.build()
        return _Rarible!!
    }

@Suppress("ObjectPropertyName")
private var _Rarible: ImageVector? = null
