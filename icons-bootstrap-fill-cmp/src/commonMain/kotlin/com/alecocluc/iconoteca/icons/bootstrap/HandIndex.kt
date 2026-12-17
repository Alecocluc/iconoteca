package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Fill.HandIndex: ImageVector
    get() {
        if (_HandIndex != null) {
            return _HandIndex!!
        }
        _HandIndex = ImageVector.Builder(
            name = "HandIndex",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 4.466f)
                verticalLineTo(1.75f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, -3.5f, 0f)
                verticalLineToRelative(5.34f)
                lineToRelative(-1.2f, 0.24f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -1.196f, 1.636f)
                lineToRelative(0.345f, 3.106f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0.405f, 1.11f)
                lineToRelative(1.433f, 2.15f)
                arcTo(1.5f, 1.5f, 0f, false, false, 6.035f, 16f)
                horizontalLineToRelative(6.385f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.302f, -0.756f)
                lineToRelative(1.395f, -2.441f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0.444f, -1.389f)
                lineToRelative(0.271f, -2.715f)
                arcToRelative(2f, 2f, 0f, false, false, -1.99f, -2.199f)
                horizontalLineToRelative(-0.581f)
                arcToRelative(5f, 5f, 0f, false, false, -0.195f, -0.248f)
                curveToRelative(-0.191f, -0.229f, -0.51f, -0.568f, -0.88f, -0.716f)
                curveToRelative(-0.364f, -0.146f, -0.846f, -0.132f, -1.158f, -0.108f)
                lineToRelative(-0.132f, 0.012f)
                arcToRelative(1.26f, 1.26f, 0f, false, false, -0.56f, -0.642f)
                arcToRelative(2.6f, 2.6f, 0f, false, false, -0.738f, -0.288f)
                curveToRelative(-0.31f, -0.062f, -0.739f, -0.058f, -1.05f, -0.046f)
                close()
            }
        }.build()
        return _HandIndex!!
    }

@Suppress("ObjectPropertyName")
private var _HandIndex: ImageVector? = null
