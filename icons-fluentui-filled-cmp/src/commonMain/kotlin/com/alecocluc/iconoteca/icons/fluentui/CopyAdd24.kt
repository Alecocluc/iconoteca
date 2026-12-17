package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CopyAdd24: ImageVector
    get() {
        if (_CopyAdd24 != null) {
            return _CopyAdd24!!
        }
        _CopyAdd24 = ImageVector.Builder(
            name = "CopyAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.5f, 12f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(17f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(18f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(18f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveToRelative(-9f, -0.25f)
                curveToRelative(0f, 1.72f, 1.03f, 3.2f, 2.5f, 3.87f)
                curveToRelative(0.03f, 1.21f, 0.38f, 2.34f, 0.97f, 3.3f)
                curveToRelative(-0.23f, 0.05f, -0.47f, 0.08f, -0.72f, 0.08f)
                horizontalLineToRelative(-5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineToRelative(-7.5f)
                curveTo(3f, 8.45f, 4.46f, 7f, 6.25f, 7f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(6.75f)
                close()
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(5.77f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -9.93f, 4.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -1.57f, -2.77f)
                verticalLineToRelative(-7.5f)
                curveTo(9.5f, 4.45f, 10.96f, 3f, 12.75f, 3f)
                horizontalLineToRelative(5f)
                close()
            }
        }.build()
        return _CopyAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _CopyAdd24: ImageVector? = null
