package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Washer32: ImageVector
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
                moveTo(16f, 11f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, -14f)
                close()
                moveToRelative(-5f, 7f)
                arcToRelative(5f, 5f, 0f, false, true, 9.99f, -0.36f)
                curveToRelative(-0.19f, 0.14f, -0.4f, 0.28f, -0.68f, 0.4f)
                curveToRelative(-0.69f, 0.3f, -1.83f, 0.48f, -3.8f, -0.01f)
                curveToRelative(-2.21f, -0.55f, -3.7f, -0.23f, -4.74f, 0.42f)
                curveToRelative(-0.26f, 0.16f, -0.48f, 0.34f, -0.68f, 0.51f)
                curveToRelative(-0.06f, -0.3f, -0.09f, -0.63f, -0.09f, -0.96f)
                close()
                moveToRelative(0.5f, -10f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
                moveTo(17f, 7f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-5f)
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
                moveTo(5f, 7.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 7.5f, 5f)
                horizontalLineToRelative(17f)
                arcTo(2.5f, 2.5f, 0f, false, true, 27f, 7.5f)
                verticalLineToRelative(17f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-17f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5f, 24.5f)
                verticalLineToRelative(-17f)
                close()
            }
        }.build()
        return _Washer32!!
    }

@Suppress("ObjectPropertyName")
private var _Washer32: ImageVector? = null
