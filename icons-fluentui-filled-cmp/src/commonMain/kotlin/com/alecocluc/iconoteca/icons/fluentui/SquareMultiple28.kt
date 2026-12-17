package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.SquareMultiple28: ImageVector
    get() {
        if (_SquareMultiple28 != null) {
            return _SquareMultiple28!!
        }
        _SquareMultiple28 = ImageVector.Builder(
            name = "SquareMultiple28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.07f, 5f)
                horizontalLineToRelative(1.55f)
                curveToRelative(0.3f, -0.87f, 1.14f, -1.5f, 2.12f, -1.5f)
                horizontalLineToRelative(9.5f)
                curveToRelative(2.35f, 0f, 4.25f, 1.9f, 4.25f, 4.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.98f, -0.62f, 1.8f, -1.49f, 2.12f)
                verticalLineToRelative(1.55f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3f, -3.67f)
                verticalLineToRelative(-9.5f)
                arcTo(5.75f, 5.75f, 0f, false, false, 20.23f, 2f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.67f, 3f)
                close()
                moveTo(5.75f, 6f)
                arcTo(3.75f, 3.75f, 0f, false, false, 2f, 9.75f)
                verticalLineToRelative(12.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 26f)
                horizontalLineToRelative(12.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 22f, 22.25f)
                verticalLineTo(9.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 18.25f, 6f)
                horizontalLineTo(5.75f)
                close()
            }
        }.build()
        return _SquareMultiple28!!
    }

@Suppress("ObjectPropertyName")
private var _SquareMultiple28: ImageVector? = null
