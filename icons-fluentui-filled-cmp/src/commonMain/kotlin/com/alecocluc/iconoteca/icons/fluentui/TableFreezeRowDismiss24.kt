package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableFreezeRowDismiss24: ImageVector
    get() {
        if (_TableFreezeRowDismiss24 != null) {
            return _TableFreezeRowDismiss24!!
        }
        _TableFreezeRowDismiss24 = ImageVector.Builder(
            name = "TableFreezeRowDismiss24",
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
                moveTo(8f, 21f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(16f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(5f)
                close()
                moveToRelative(3.18f, -5f)
                arcToRelative(6.52f, 6.52f, 0f, false, false, 0.84f, 5f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(1.68f)
                close()
                moveToRelative(8.67f, -0.85f)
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
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(5.77f)
                arcToRelative(6.47f, 6.47f, 0f, false, false, -5f, -0.84f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(3.5f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(9.5f)
                horizontalLineTo(8f)
                verticalLineToRelative(5f)
                horizontalLineTo(3f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(-3.25f, 8.73f)
                arcToRelative(6.53f, 6.53f, 0f, false, false, -2.77f, 2.77f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(2.23f)
                close()
            }
        }.build()
        return _TableFreezeRowDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _TableFreezeRowDismiss24: ImageVector? = null
