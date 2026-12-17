package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Gift24: ImageVector
    get() {
        if (_Gift24 != null) {
            return _Gift24!!
        }
        _Gift24 = ImageVector.Builder(
            name = "Gift24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.25f, 13f)
                verticalLineToRelative(9f)
                horizontalLineToRelative(-4f)
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 18.75f)
                verticalLineTo(13f)
                horizontalLineToRelative(7.25f)
                close()
                moveTo(20f, 13f)
                verticalLineToRelative(5.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-9f)
                horizontalLineTo(20f)
                close()
                moveTo(14.5f, 2f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 2.74f, 5f)
                horizontalLineToRelative(2.51f)
                curveToRelative(0.69f, 0f, 1.25f, 0.47f, 1.25f, 1.04f)
                verticalLineToRelative(2.92f)
                curveToRelative(0f, 0.57f, -0.56f, 1.04f, -1.25f, 1.04f)
                horizontalLineToRelative(-7f)
                verticalLineTo(7f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(-7f)
                curveTo(3.56f, 12f, 3f, 11.53f, 3f, 10.96f)
                verticalLineTo(8.04f)
                curveTo(3f, 7.47f, 3.56f, 7f, 4.25f, 7f)
                horizontalLineToRelative(2.51f)
                arcTo(3.25f, 3.25f, 0f, false, true, 12f, 3.17f)
                curveTo(12.6f, 2.46f, 13.5f, 2f, 14.5f, 2f)
                close()
                moveToRelative(-5f, 1.5f)
                arcTo(1.75f, 1.75f, 0f, false, false, 9.36f, 7f)
                horizontalLineTo(11.25f)
                verticalLineTo(5.11f)
                curveToRelative(-0.08f, -0.9f, -0.83f, -1.61f, -1.75f, -1.61f)
                close()
                moveToRelative(5f, 0f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(1.75f)
                arcToRelative(1.75f, 1.75f, 0f, true, false, 0f, -3.5f)
                close()
            }
        }.build()
        return _Gift24!!
    }

@Suppress("ObjectPropertyName")
private var _Gift24: ImageVector? = null
