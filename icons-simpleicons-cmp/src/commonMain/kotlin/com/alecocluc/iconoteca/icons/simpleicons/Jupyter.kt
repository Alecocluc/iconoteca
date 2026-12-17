package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Jupyter: ImageVector
    get() {
        if (_Jupyter != null) {
            return _Jupyter!!
        }
        _Jupyter = ImageVector.Builder(
            name = "Jupyter",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.157f, 22.201f)
                arcTo(1.784f, 1.799f, 0f, false, true, 5.374f, 24f)
                arcToRelative(1.784f, 1.799f, 0f, false, true, -1.784f, -1.799f)
                arcToRelative(1.784f, 1.799f, 0f, false, true, 1.784f, -1.799f)
                arcToRelative(1.784f, 1.799f, 0f, false, true, 1.783f, 1.799f)
                close()
                moveTo(20.582f, 1.427f)
                arcToRelative(1.415f, 1.427f, 0f, false, true, -1.415f, 1.428f)
                arcToRelative(1.415f, 1.427f, 0f, false, true, -1.416f, -1.428f)
                arcTo(1.415f, 1.427f, 0f, false, true, 19.167f, 0f)
                arcToRelative(1.415f, 1.427f, 0f, false, true, 1.415f, 1.427f)
                close()
                moveTo(4.992f, 3.336f)
                arcTo(1.047f, 1.056f, 0f, false, true, 3.946f, 4.39f)
                arcToRelative(1.047f, 1.056f, 0f, false, true, -1.047f, -1.055f)
                arcTo(1.047f, 1.056f, 0f, false, true, 3.946f, 2.28f)
                arcToRelative(1.047f, 1.056f, 0f, false, true, 1.046f, 1.056f)
                close()
                moveToRelative(7.336f, 1.517f)
                curveToRelative(3.769f, 0f, 7.06f, 1.38f, 8.768f, 3.424f)
                arcToRelative(9.363f, 9.363f, 0f, false, false, -3.393f, -4.547f)
                arcToRelative(9.238f, 9.238f, 0f, false, false, -5.377f, -1.728f)
                arcTo(9.238f, 9.238f, 0f, false, false, 6.95f, 3.73f)
                arcToRelative(9.363f, 9.363f, 0f, false, false, -3.394f, 4.547f)
                curveToRelative(1.713f, -2.04f, 5.004f, -3.424f, 8.772f, -3.424f)
                close()
                moveToRelative(0.001f, 13.295f)
                curveToRelative(-3.768f, 0f, -7.06f, -1.381f, -8.768f, -3.425f)
                arcToRelative(9.363f, 9.363f, 0f, false, false, 3.394f, 4.547f)
                arcTo(9.238f, 9.238f, 0f, false, false, 12.33f, 21f)
                arcToRelative(9.238f, 9.238f, 0f, false, false, 5.377f, -1.729f)
                arcToRelative(9.363f, 9.363f, 0f, false, false, 3.393f, -4.547f)
                curveToRelative(-1.712f, 2.044f, -5.003f, 3.425f, -8.772f, 3.425f)
                close()
            }
        }.build()
        return _Jupyter!!
    }

@Suppress("ObjectPropertyName")
private var _Jupyter: ImageVector? = null
