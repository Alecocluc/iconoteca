package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Document32: ImageVector
    get() {
        if (_Document32 != null) {
            return _Document32!!
        }
        _Document32 = ImageVector.Builder(
            name = "Document32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 2f)
                horizontalLineTo(8.25f)
                arcTo(3.25f, 3.25f, 0f, false, false, 5f, 5.25f)
                verticalLineToRelative(21.5f)
                curveTo(5f, 28.55f, 6.46f, 30f, 8.25f, 30f)
                horizontalLineToRelative(15.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(13f)
                horizontalLineToRelative(-7.75f)
                arcTo(3.25f, 3.25f, 0f, false, true, 16f, 9.75f)
                verticalLineTo(2f)
                close()
                moveToRelative(10.86f, 9f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -0.81f, -1.37f)
                lineToRelative(-6.68f, -6.68f)
                arcTo(3.25f, 3.25f, 0f, false, false, 18f, 2.14f)
                verticalLineToRelative(7.61f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(7.61f)
                close()
            }
        }.build()
        return _Document32!!
    }

@Suppress("ObjectPropertyName")
private var _Document32: ImageVector? = null
