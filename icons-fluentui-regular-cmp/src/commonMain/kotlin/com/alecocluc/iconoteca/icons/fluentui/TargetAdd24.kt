package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TargetAdd24: ImageVector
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
                moveTo(3.5f, 12f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 8.23f, 8.5f)
                curveToRelative(0.28f, 0.54f, 0.64f, 1.03f, 1.05f, 1.47f)
                lineTo(12f, 22f)
                arcToRelative(10f, 10f, 0f, true, true, 9.97f, -9.22f)
                arcToRelative(6.52f, 6.52f, 0f, false, false, -1.47f, -1.05f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -17f, 0.27f)
                close()
                moveToRelative(7.6f, 4.4f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 5.3f, -5.3f)
                arcToRelative(6.55f, 6.55f, 0f, false, true, 1.52f, -0.09f)
                arcToRelative(6f, 6f, 0f, true, false, -6.9f, 6.9f)
                arcToRelative(6.63f, 6.63f, 0f, false, true, 0.07f, -1.5f)
                close()
                moveToRelative(0.92f, -2.4f)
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
