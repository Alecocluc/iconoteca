package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Thumbtack: ImageVector
    get() {
        if (_Thumbtack != null) {
            return _Thumbtack!!
        }
        _Thumbtack = ImageVector.Builder(
            name = "Thumbtack",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.18f, 6.38f)
                horizontalLineToRelative(11.69f)
                verticalLineToRelative(2.68f)
                horizontalLineTo(6.17f)
                close()
                moveToRelative(7.27f, 3.8f)
                verticalLineToRelative(3.14f)
                curveToRelative(0f, 3.23f, -0.02f, 3.74f, -0.14f, 4.36f)
                arcToRelative(7.95f, 7.95f, 0f, false, true, -1.3f, 2.87f)
                curveToRelative(-0.03f, 0f, -0.78f, -1.35f, -0.9f, -1.62f)
                curveToRelative(-0.17f, -0.4f, -0.3f, -0.8f, -0.4f, -1.25f)
                lineToRelative(-0.09f, -0.41f)
                lineToRelative(-0.02f, -5.78f)
                lineToRelative(0.16f, -0.2f)
                arcToRelative(3.3f, 3.3f, 0f, false, true, 2.44f, -1.1f)
                close()
                moveTo(12f, 0f)
                arcTo(12f, 12f, 0f, false, false, 0f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                arcTo(12f, 12f, 0f, false, false, 12f, 0f)
                close()
            }
        }.build()
        return _Thumbtack!!
    }

@Suppress("ObjectPropertyName")
private var _Thumbtack: ImageVector? = null
