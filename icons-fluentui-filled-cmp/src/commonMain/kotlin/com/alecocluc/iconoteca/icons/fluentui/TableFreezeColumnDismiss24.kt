package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableFreezeColumnDismiss24: ImageVector
    get() {
        if (_TableFreezeColumnDismiss24 != null) {
            return _TableFreezeColumnDismiss24!!
        }
        _TableFreezeColumnDismiss24 = ImageVector.Builder(
            name = "TableFreezeColumnDismiss24",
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
                moveToRelative(-3f, -4f)
                horizontalLineToRelative(-5f)
                verticalLineTo(4.5f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(9.5f)
                verticalLineTo(16f)
                horizontalLineToRelative(1.68f)
                arcToRelative(6.52f, 6.52f, 0f, false, false, 0.84f, 5f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(8.25f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(5.35f, 7.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-1.65f, 1.64f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.64f, 1.65f)
                lineToRelative(-1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(1.65f, -1.64f)
                lineToRelative(1.65f, 1.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineToRelative(-1.64f, -1.65f)
                lineToRelative(1.64f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveToRelative(-5.35f, -3.42f)
                arcToRelative(6.53f, 6.53f, 0f, false, false, -2.77f, 2.77f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2.23f)
                close()
                moveToRelative(6.5f, 0.3f)
                arcToRelative(6.47f, 6.47f, 0f, false, false, -5f, -0.85f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2.52f)
                close()
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineTo(8f)
                horizontalLineToRelative(-5f)
                verticalLineTo(3f)
                horizontalLineToRelative(1.75f)
                close()
            }
        }.build()
        return _TableFreezeColumnDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _TableFreezeColumnDismiss24: ImageVector? = null
