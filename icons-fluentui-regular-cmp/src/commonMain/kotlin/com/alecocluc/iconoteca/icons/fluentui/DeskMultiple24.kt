package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DeskMultiple24: ImageVector
    get() {
        if (_DeskMultiple24 != null) {
            return _DeskMultiple24!!
        }
        _DeskMultiple24 = ImageVector.Builder(
            name = "DeskMultiple24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.63f, 5f)
                curveToRelative(0.3f, -0.87f, 1.14f, -1.5f, 2.12f, -1.5f)
                horizontalLineToRelative(10.5f)
                arcTo(4.75f, 4.75f, 0f, false, true, 22f, 8.25f)
                verticalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.04f)
                verticalLineTo(8.25f)
                curveToRelative(0f, -1.8f, -1.45f, -3.25f, -3.25f, -3.25f)
                horizontalLineTo(4.63f)
                close()
                moveTo(2f, 8.25f)
                curveTo(2f, 7.01f, 3f, 6f, 4.25f, 6f)
                horizontalLineToRelative(13f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(11f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(11.5f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(6.25f)
                curveTo(11f, 18.99f, 10f, 20f, 8.75f, 20f)
                horizontalLineToRelative(-4.5f)
                curveTo(3.01f, 20f, 2f, 19f, 2f, 17.75f)
                verticalLineToRelative(-9.5f)
                close()
                moveToRelative(7.5f, 3.25f)
                horizontalLineToRelative(-6f)
                verticalLineToRelative(6.25f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(11.5f)
                close()
                moveToRelative(-6f, -1.5f)
                horizontalLineTo(18f)
                verticalLineTo(8.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(10f)
                close()
                moveToRelative(2.25f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _DeskMultiple24!!
    }

@Suppress("ObjectPropertyName")
private var _DeskMultiple24: ImageVector? = null
