package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MoneyDismiss24: ImageVector
    get() {
        if (_MoneyDismiss24 != null) {
            return _MoneyDismiss24!!
        }
        _MoneyDismiss24 = ImageVector.Builder(
            name = "MoneyDismiss24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 8f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveTo(9f, 11f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveTo(2f, 7.25f)
                curveTo(2f, 6.01f, 3f, 5f, 4.25f, 5f)
                horizontalLineToRelative(12.5f)
                curveTo(17.99f, 5f, 19f, 6f, 19f, 7.25f)
                verticalLineToRelative(3.92f)
                arcToRelative(6.52f, 6.52f, 0f, false, false, -1.5f, -0.17f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(-0.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(6.5f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(0.75f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(0.75f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(4.81f)
                curveToRelative(-0.15f, 0.48f, -0.25f, 0.98f, -0.3f, 1.5f)
                horizontalLineTo(4.26f)
                curveTo(3.01f, 17f, 2f, 16f, 2f, 14.75f)
                verticalLineToRelative(-7.5f)
                close()
                moveToRelative(2.25f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(8f)
                horizontalLineToRelative(0.75f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(6.5f)
                horizontalLineToRelative(-0.75f)
                close()
                moveTo(17.5f, 8f)
                verticalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(16f)
                verticalLineToRelative(0.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(0.75f)
                close()
                moveToRelative(-14f, 6.75f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(5f)
                verticalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(0.75f)
                close()
                moveToRelative(0.9f, 3.75f)
                horizontalLineToRelative(6.68f)
                curveToRelative(0.08f, 0.52f, 0.22f, 1.03f, 0.42f, 1.5f)
                horizontalLineTo(7f)
                arcToRelative(3f, 3f, 0f, false, true, -2.6f, -1.5f)
                close()
                moveToRelative(16.1f, -6.77f)
                curveToRelative(0.55f, 0.29f, 1.06f, 0.65f, 1.5f, 1.08f)
                verticalLineTo(10f)
                arcToRelative(3f, 3f, 0f, false, false, -1.5f, -2.6f)
                verticalLineToRelative(4.33f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-7.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.64f, 1.65f)
                lineToRelative(-1.64f, 1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.65f, -1.64f)
                lineToRelative(1.65f, 1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.64f, -1.65f)
                lineToRelative(1.64f, -1.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.65f, 1.64f)
                lineToRelative(-1.65f, -1.64f)
                close()
            }
        }.build()
        return _MoneyDismiss24!!
    }

@Suppress("ObjectPropertyName")
private var _MoneyDismiss24: ImageVector? = null
