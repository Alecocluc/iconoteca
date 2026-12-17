package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.DocumentHeaderFooter32: ImageVector
    get() {
        if (_DocumentHeaderFooter32 != null) {
            return _DocumentHeaderFooter32!!
        }
        _DocumentHeaderFooter32 = ImageVector.Builder(
            name = "DocumentHeaderFooter32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.75f, 2f)
                curveTo(26.55f, 2f, 28f, 3.46f, 28f, 5.25f)
                verticalLineToRelative(21.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(7.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 26.92f)
                verticalLineTo(5.25f)
                curveTo(4f, 3.45f, 5.46f, 2f, 7.25f, 2f)
                horizontalLineToRelative(17.5f)
                close()
                moveTo(7.25f, 3f)
                curveTo(6.01f, 3f, 5f, 4f, 5f, 5.25f)
                verticalLineToRelative(21.5f)
                lineToRelative(0.01f, 0.23f)
                arcTo(2.25f, 2.25f, 0f, false, false, 7.25f, 29f)
                horizontalLineToRelative(17.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(5.25f)
                curveTo(27f, 4.01f, 26f, 3f, 24.75f, 3f)
                horizontalLineTo(7.25f)
                close()
                moveTo(21.5f, 21f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                horizontalLineToRelative(-11f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                horizontalLineToRelative(11f)
                close()
                moveToRelative(0f, -14f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                horizontalLineToRelative(-11f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                horizontalLineToRelative(11f)
                close()
            }
        }.build()
        return _DocumentHeaderFooter32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentHeaderFooter32: ImageVector? = null
