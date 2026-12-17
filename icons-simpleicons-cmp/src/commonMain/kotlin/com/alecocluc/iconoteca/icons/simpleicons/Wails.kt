package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Wails: ImageVector
    get() {
        if (_Wails != null) {
            return _Wails!!
        }
        _Wails = ImageVector.Builder(
            name = "Wails",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19.67f, 5.252f)
                lineToRelative(-7.856f, 5.039f)
                lineToRelative(-0.369f, -0.459f)
                lineToRelative(-8.69f, -0.283f)
                lineToRelative(1.891f, 1.904f)
                lineToRelative(5.221f, 0.106f)
                lineToRelative(1.63f, 1.656f)
                lineToRelative(-5.878f, 0.662f)
                lineToRelative(1.77f, 1.783f)
                lineToRelative(5.34f, -1.185f)
                lineToRelative(0.003f, -0.006f)
                lineToRelative(0.993f, 1.168f)
                lineToRelative(-3.079f, 3.11f)
                lineToRelative(7.399f, 0.001f)
                lineToRelative(-1.582f, -5.002f)
                lineToRelative(2.209f, 3.14f)
                horizontalLineTo(24f)
                lineToRelative(-5.385f, -2.415f)
                horizontalLineToRelative(4.121f)
                lineToRelative(-5.384f, -2.418f)
                horizontalLineToRelative(4.117f)
                lineTo(16.297f, 9.73f)
                lineToRelative(1.088f, -1.443f)
                lineToRelative(4.09f, -1.076f)
                lineToRelative(-3.467f, 0.248f)
                lineToRelative(1.662f, -2.207f)
                close()
                moveToRelative(-3.635f, 2.322f)
                lineToRelative(-6.039f, 0.43f)
                lineToRelative(1.455f, 1.826f)
                lineToRelative(1.813f, -0.476f)
                lineToRelative(2.771f, -1.78f)
                close()
                moveToRelative(-0.252f, 2.84f)
                lineToRelative(-0.86f, 1.145f)
                lineToRelative(-0.001f, -0.002f)
                lineToRelative(0.154f, -0.205f)
                lineToRelative(0.707f, -0.938f)
                close()
                moveTo(0f, 12.2f)
                lineToRelative(5.615f, 1.033f)
                lineToRelative(-1.017f, -1.027f)
                lineTo(0f, 12.2f)
                close()
            }
        }.build()
        return _Wails!!
    }

@Suppress("ObjectPropertyName")
private var _Wails: ImageVector? = null
