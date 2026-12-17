package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookDatabase20: ImageVector
    get() {
        if (_BookDatabase20 != null) {
            return _BookDatabase20!!
        }
        _BookDatabase20 = ImageVector.Builder(
            name = "BookDatabase20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(5f)
                close()
                moveToRelative(1f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(6f)
                verticalLineTo(5f)
                horizontalLineTo(7f)
                close()
                moveTo(4f, 4f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(3.5f)
                curveToRelative(-0.21f, -0.3f, -0.37f, -0.63f, -0.45f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-1f)
                horizontalLineTo(5f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4.01f)
                curveToRelative(0.34f, 0.02f, 0.68f, 0.06f, 1f, 0.12f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
                moveToRelative(13f, 5.42f)
                arcTo(7.86f, 7.86f, 0f, false, false, 14.5f, 9f)
                curveToRelative(-2.49f, 0f, -4.5f, 1.12f, -4.5f, 2.5f)
                reflectiveCurveToRelative(2.01f, 2.5f, 4.5f, 2.5f)
                reflectiveCurveToRelative(4.5f, -1.12f, 4.5f, -2.5f)
                curveToRelative(0f, -0.87f, -0.8f, -1.63f, -2f, -2.08f)
                close()
                moveToRelative(1.17f, 4.72f)
                curveToRelative(-1f, 0.55f, -2.29f, 0.86f, -3.67f, 0.86f)
                reflectiveCurveToRelative(-2.68f, -0.3f, -3.67f, -0.86f)
                curveToRelative(-0.29f, -0.16f, -0.58f, -0.36f, -0.83f, -0.59f)
                verticalLineToRelative(2.95f)
                curveToRelative(0f, 1.38f, 2.01f, 2.5f, 4.5f, 2.5f)
                reflectiveCurveToRelative(4.5f, -1.12f, 4.5f, -2.5f)
                arcToRelative(2959.09f, 2959.09f, 0f, false, true, 0f, -2.95f)
                curveToRelative(-0.25f, 0.23f, -0.54f, 0.43f, -0.83f, 0.6f)
                close()
            }
        }.build()
        return _BookDatabase20!!
    }

@Suppress("ObjectPropertyName")
private var _BookDatabase20: ImageVector? = null
