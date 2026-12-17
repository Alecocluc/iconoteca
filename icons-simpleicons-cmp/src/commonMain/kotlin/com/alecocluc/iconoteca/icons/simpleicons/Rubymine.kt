package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Rubymine: ImageVector
    get() {
        if (_Rubymine != null) {
            return _Rubymine!!
        }
        _Rubymine = ImageVector.Builder(
            name = "Rubymine",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 0f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(24f)
                verticalLineTo(0f)
                close()
                moveToRelative(3.056f, 3f)
                horizontalLineTo(6.92f)
                quadToRelative(0.945f, 0f, 1.665f, 0.347f)
                reflectiveQuadToRelative(1.106f, 0.977f)
                curveToRelative(0.262f, 0.42f, 0.392f, 0.902f, 0.392f, 1.46f)
                quadToRelative(0f, 0.835f, -0.399f, 1.478f)
                arcToRelative(2.6f, 2.6f, 0f, false, true, -1.125f, 0.99f)
                arcToRelative(2f, 2f, 0f, false, true, -0.297f, 0.103f)
                quadToRelative(-0.066f, 0.02f, -0.13f, 0.04f)
                lineTo(10.276f, 12f)
                horizontalLineTo(8.264f)
                lineToRelative(-1.94f, -3.4f)
                horizontalLineTo(4.811f)
                verticalLineTo(12f)
                horizontalLineTo(3.056f)
                close()
                moveToRelative(8.51f, 0f)
                horizontalLineToRelative(2.444f)
                lineToRelative(1.851f, 5.907f)
                lineToRelative(0.154f, 0.773f)
                lineToRelative(0.136f, -0.773f)
                lineTo(17.937f, 3f)
                horizontalLineToRelative(2.482f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(-1.736f)
                verticalLineTo(5.578f)
                lineToRelative(0.026f, -0.47f)
                lineTo(16.613f, 12f)
                horizontalLineTo(15.34f)
                lineToRelative(-2.07f, -6.846f)
                lineToRelative(0.026f, 0.424f)
                verticalLineTo(12f)
                horizontalLineToRelative(-1.73f)
                close()
                moveTo(4.812f, 4.459f)
                verticalLineTo(7.14f)
                horizontalLineToRelative(1.993f)
                quadToRelative(0.444f, -0.001f, 0.771f, -0.161f)
                quadToRelative(0.335f, -0.167f, 0.515f, -0.47f)
                curveToRelative(0.12f, -0.205f, 0.18f, -0.439f, 0.18f, -0.713f)
                quadToRelative(0f, -0.411f, -0.18f, -0.707f)
                arcToRelative(1.17f, 1.17f, 0f, false, false, -0.515f, -0.462f)
                arcToRelative(1.7f, 1.7f, 0f, false, false, -0.77f, -0.168f)
                close()
                moveTo(2.996f, 19.2f)
                horizontalLineToRelative(9.6f)
                verticalLineTo(21f)
                horizontalLineToRelative(-9.6f)
                close()
            }
        }.build()
        return _Rubymine!!
    }

@Suppress("ObjectPropertyName")
private var _Rubymine: ImageVector? = null
