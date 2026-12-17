package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DeskMultiple16: ImageVector
    get() {
        if (_DeskMultiple16 != null) {
            return _DeskMultiple16!!
        }
        _DeskMultiple16 = ImageVector.Builder(
            name = "DeskMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 11.25f)
                curveTo(7f, 12.22f, 6.22f, 13f, 5.25f, 13f)
                horizontalLineToRelative(-2.5f)
                curveTo(1.78f, 13f, 1f, 12.22f, 1f, 11.25f)
                verticalLineTo(7f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(4.25f)
                close()
                moveTo(11.25f, 4f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(6.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(6f)
                horizontalLineTo(1f)
                verticalLineToRelative(-0.25f)
                curveTo(1f, 4.78f, 1.78f, 4f, 2.75f, 4f)
                horizontalLineToRelative(8.5f)
                close()
                moveToRelative(0f, -2f)
                arcTo(3.75f, 3.75f, 0f, false, true, 15f, 5.75f)
                verticalLineToRelative(4.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(5.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 11.25f, 3f)
                horizontalLineTo(3.17f)
                curveToRelative(0.28f, -0.6f, 0.88f, -1f, 1.58f, -1f)
                horizontalLineToRelative(6.5f)
                close()
                moveTo(3f, 8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(3f)
                close()
            }
        }.build()
        return _DeskMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _DeskMultiple16: ImageVector? = null
