package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Washer32: ImageVector
    get() {
        if (_Washer32 != null) {
            return _Washer32!!
        }
        _Washer32 = ImageVector.Builder(
            name = "Washer32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 18.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 10.86f, -1.22f)
                curveToRelative(-0.26f, 0.28f, -0.56f, 0.55f, -1.05f, 0.76f)
                curveToRelative(-0.69f, 0.3f, -1.83f, 0.48f, -3.8f, -0.01f)
                curveToRelative(-2.21f, -0.55f, -3.7f, -0.23f, -4.74f, 0.42f)
                curveToRelative(-0.5f, 0.31f, -0.87f, 0.68f, -1.15f, 1f)
                lineToRelative(-0.03f, 0.04f)
                arcToRelative(5.54f, 5.54f, 0f, false, true, -0.09f, -0.99f)
                close()
                moveTo(7.5f, 3f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 7.5f)
                verticalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 7.5f, 29f)
                horizontalLineToRelative(17f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 24.5f, 3f)
                horizontalLineToRelative(-17f)
                close()
                moveToRelative(8.5f, 8f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveToRelative(-4.5f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveTo(17f, 7f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
            }
        }.build()
        return _Washer32!!
    }

@Suppress("ObjectPropertyName")
private var _Washer32: ImageVector? = null
