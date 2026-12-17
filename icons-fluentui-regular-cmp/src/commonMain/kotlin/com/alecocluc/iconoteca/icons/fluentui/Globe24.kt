package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Globe24: ImageVector
    get() {
        if (_Globe24 != null) {
            return _Globe24!!
        }
        _Globe24 = ImageVector.Builder(
            name = "Globe24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
                moveToRelative(2.94f, 14.5f)
                horizontalLineTo(9.06f)
                curveToRelative(0.65f, 2.41f, 1.79f, 4f, 2.94f, 4f)
                reflectiveCurveToRelative(2.29f, -1.59f, 2.94f, -4f)
                close()
                moveToRelative(-7.43f, 0f)
                horizontalLineTo(4.79f)
                arcToRelative(8.53f, 8.53f, 0f, false, false, 4.09f, 3.41f)
                curveToRelative(-0.52f, -0.82f, -0.95f, -1.85f, -1.27f, -3.02f)
                lineToRelative(-0.1f, -0.39f)
                close()
                moveToRelative(11.7f, 0f)
                horizontalLineTo(16.5f)
                curveToRelative(-0.32f, 1.33f, -0.79f, 2.5f, -1.37f, 3.41f)
                arcToRelative(8.53f, 8.53f, 0f, false, false, 3.9f, -3.13f)
                lineToRelative(0.2f, -0.28f)
                close()
                moveTo(7.1f, 10f)
                horizontalLineTo(3.74f)
                verticalLineToRelative(0.02f)
                arcToRelative(8.52f, 8.52f, 0f, false, false, 0.3f, 4.98f)
                horizontalLineToRelative(3.18f)
                arcToRelative(20.3f, 20.3f, 0f, false, true, -0.13f, -5f)
                close()
                moveToRelative(8.3f, 0f)
                horizontalLineTo(8.6f)
                arcToRelative(18.97f, 18.97f, 0f, false, false, 0.14f, 5f)
                horizontalLineToRelative(6.52f)
                arcToRelative(18.5f, 18.5f, 0f, false, false, 0.14f, -5f)
                close()
                moveToRelative(4.87f, 0f)
                horizontalLineToRelative(-3.35f)
                arcToRelative(20.85f, 20.85f, 0f, false, true, -0.13f, 5f)
                horizontalLineToRelative(3.18f)
                arcToRelative(8.48f, 8.48f, 0f, false, false, 0.3f, -5f)
                close()
                moveTo(8.88f, 4.09f)
                horizontalLineToRelative(-0.02f)
                arcToRelative(8.53f, 8.53f, 0f, false, false, -4.61f, 4.4f)
                lineToRelative(3.05f, 0.01f)
                curveToRelative(0.31f, -1.75f, 0.86f, -3.28f, 1.58f, -4.41f)
                close()
                moveToRelative(3.12f, -0.6f)
                lineToRelative(-0.12f, 0.01f)
                curveToRelative(-1.26f, 0.12f, -2.48f, 2.12f, -3.05f, 5f)
                horizontalLineToRelative(6.34f)
                curveToRelative(-0.56f, -2.87f, -1.78f, -4.87f, -3.04f, -5f)
                horizontalLineTo(12f)
                close()
                moveToRelative(3.12f, 0.6f)
                lineToRelative(0.1f, 0.17f)
                arcTo(12.64f, 12.64f, 0f, false, true, 16.7f, 8.5f)
                horizontalLineToRelative(3.05f)
                arcToRelative(8.53f, 8.53f, 0f, false, false, -4.34f, -4.29f)
                lineToRelative(-0.29f, -0.12f)
                close()
            }
        }.build()
        return _Globe24!!
    }

@Suppress("ObjectPropertyName")
private var _Globe24: ImageVector? = null
