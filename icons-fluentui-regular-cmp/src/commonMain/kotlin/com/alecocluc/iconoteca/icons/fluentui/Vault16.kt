package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Vault16: ImageVector
    get() {
        if (_Vault16 != null) {
            return _Vault16!!
        }
        _Vault16 = ImageVector.Builder(
            name = "Vault16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 6f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(7f, 2f)
                curveToRelative(0f, 0.23f, -0.05f, 0.45f, -0.15f, 0.65f)
                lineToRelative(0.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-0.5f, -0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.3f, 0f)
                lineToRelative(-0.5f, 0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineToRelative(0.5f, -0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -1.3f)
                lineToRelative(-0.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(0.5f, 0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.3f, 0f)
                lineToRelative(0.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                lineToRelative(-0.5f, 0.5f)
                curveToRelative(0.1f, 0.2f, 0.15f, 0.42f, 0.15f, 0.65f)
                close()
                moveToRelative(-1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
                moveTo(1f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 15f, 5.5f)
                verticalLineToRelative(5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 10.5f)
                verticalLineToRelative(-5f)
                close()
                moveTo(3.5f, 4f)
                curveTo(2.67f, 4f, 2f, 4.67f, 2f, 5.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(9f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _Vault16!!
    }

@Suppress("ObjectPropertyName")
private var _Vault16: ImageVector? = null
