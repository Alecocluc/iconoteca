package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Datacamp: ImageVector
    get() {
        if (_Datacamp != null) {
            return _Datacamp!!
        }
        _Datacamp = ImageVector.Builder(
            name = "Datacamp",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.946f, 18.151f)
                verticalLineToRelative(-5.239f)
                lineTo(21.209f, 8.2f)
                lineTo(19.2f, 7.048f)
                lineToRelative(-6.254f, 3.567f)
                verticalLineTo(5.36f)
                curveToRelative(0f, -0.356f, -0.192f, -0.689f, -0.5f, -0.866f)
                lineTo(4.922f, 0.177f)
                arcToRelative(1.434f, 1.434f, 0f, false, false, -1.455f, 0.044f)
                arcToRelative(1.438f, 1.438f, 0f, false, false, -0.676f, 1.224f)
                verticalLineToRelative(14.777f)
                arcTo(1.44f, 1.44f, 0f, false, false, 4.92f, 17.49f)
                lineToRelative(6.032f, -3.44f)
                verticalLineToRelative(4.683f)
                arcToRelative(1f, 1f, 0f, false, false, 0.504f, 0.867f)
                lineToRelative(7.73f, 4.4f)
                lineToRelative(2.01f, -1.152f)
                lineToRelative(-8.25f, -4.697f)
                close()
                moveTo(10.953f, 5.938f)
                verticalLineToRelative(5.814f)
                lineTo(4.785f, 15.27f)
                verticalLineTo(2.4f)
                lineToRelative(6.168f, 3.539f)
                verticalLineToRelative(-0.001f)
                close()
            }
        }.build()
        return _Datacamp!!
    }

@Suppress("ObjectPropertyName")
private var _Datacamp: ImageVector? = null
