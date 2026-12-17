package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TargetAdd24: ImageVector
    get() {
        if (_TargetAdd24 != null) {
            return _TargetAdd24!!
        }
        _TargetAdd24 = ImageVector.Builder(
            name = "TargetAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 12f)
                arcToRelative(8f, 8f, 0f, false, false, 7.5f, 7.98f)
                curveToRelative(0.3f, 0.75f, 0.74f, 1.42f, 1.28f, 1.99f)
                lineTo(12f, 22f)
                arcToRelative(10f, 10f, 0f, true, true, 9.97f, -9.22f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -1.99f, -1.29f)
                arcTo(8f, 8f, 0f, false, false, 4f, 12f)
                close()
                moveToRelative(7.2f, 3.92f)
                arcToRelative(4f, 4f, 0f, true, true, 4.72f, -4.73f)
                arcToRelative(6.52f, 6.52f, 0f, false, true, 2f, -0.18f)
                arcToRelative(6f, 6f, 0f, true, false, -6.9f, 6.9f)
                arcToRelative(6.62f, 6.62f, 0f, false, true, 0.17f, -2f)
                close()
                moveToRelative(0.82f, -1.92f)
                horizontalLineTo(12f)
                arcToRelative(2f, 2f, 0f, true, true, 2f, -2f)
                verticalLineToRelative(0.02f)
                curveToRelative(-0.8f, 0.51f, -1.47f, 1.19f, -1.98f, 1.98f)
                close()
                moveToRelative(5.48f, -2f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveToRelative(0.5f, 8.5f)
                verticalLineTo(18f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(18f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineTo(17f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(17f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                close()
            }
        }.build()
        return _TargetAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _TargetAdd24: ImageVector? = null
