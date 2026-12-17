package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Beaker16: ImageVector
    get() {
        if (_Beaker16 != null) {
            return _Beaker16!!
        }
        _Beaker16 = ImageVector.Builder(
            name = "Beaker16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 3f)
                horizontalLineTo(6f)
                verticalLineToRelative(3.69f)
                curveToRelative(0f, 0.44f, -0.12f, 0.88f, -0.34f, 1.26f)
                lineToRelative(-2.21f, 3.8f)
                arcTo(1.5f, 1.5f, 0f, false, false, 4.75f, 14f)
                horizontalLineToRelative(6.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.3f, -2.26f)
                lineToRelative(-2.21f, -3.8f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10f, 6.7f)
                verticalLineTo(3f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveTo(7f, 6.69f)
                verticalLineTo(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(3.69f)
                curveToRelative(0f, 0.62f, 0.16f, 1.23f, 0.48f, 1.76f)
                lineTo(9.8f, 9f)
                horizontalLineTo(6.2f)
                lineToRelative(0.32f, -0.55f)
                arcTo(3.5f, 3.5f, 0f, false, false, 7f, 6.7f)
                close()
                moveTo(5.62f, 10f)
                horizontalLineToRelative(4.76f)
                lineToRelative(1.31f, 2.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.43f, 0.75f)
                horizontalLineTo(4.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.43f, -0.75f)
                lineTo(5.62f, 10f)
                close()
            }
        }.build()
        return _Beaker16!!
    }

@Suppress("ObjectPropertyName")
private var _Beaker16: ImageVector? = null
