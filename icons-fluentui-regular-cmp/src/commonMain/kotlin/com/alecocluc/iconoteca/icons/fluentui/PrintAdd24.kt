package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PrintAdd24: ImageVector
    get() {
        if (_PrintAdd24 != null) {
            return _PrintAdd24!!
        }
        _PrintAdd24 = ImageVector.Builder(
            name = "PrintAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveTo(18f, 7f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineTo(7f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineTo(17f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(18f)
                close()
                moveToRelative(2.5f, 9.25f)
                verticalLineToRelative(-3.98f)
                arcToRelative(6.52f, 6.52f, 0f, false, false, 1.5f, -1.08f)
                verticalLineToRelative(5.06f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.24f, 2.25f)
                horizontalLineTo(18f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-7.5f)
                curveTo(7.01f, 22f, 6f, 21f, 6f, 19.75f)
                verticalLineTo(18.5f)
                horizontalLineTo(4.25f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-6f)
                curveTo(2f, 8.45f, 3.46f, 7f, 5.25f, 7f)
                horizontalLineTo(6f)
                verticalLineToRelative(-0.75f)
                curveTo(6f, 5.01f, 7f, 4f, 8.25f, 4f)
                horizontalLineToRelative(3.25f)
                curveToRelative(-0.2f, 0.47f, -0.34f, 0.98f, -0.42f, 1.5f)
                horizontalLineTo(8.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(3.52f)
                curveToRelative(0.04f, 0.52f, 0.14f, 1.03f, 0.3f, 1.5f)
                horizontalLineTo(5.24f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.79f, -1.75f, 1.75f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1.75f)
                curveTo(6f, 14.01f, 7f, 13f, 8.25f, 13f)
                horizontalLineToRelative(7.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineTo(17f)
                horizontalLineToRelative(1.78f)
                curveToRelative(0.4f, -0.01f, 0.73f, -0.34f, 0.73f, -0.75f)
                close()
                moveToRelative(-4f, -1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-4.5f)
                close()
            }
        }.build()
        return _PrintAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _PrintAdd24: ImageVector? = null
