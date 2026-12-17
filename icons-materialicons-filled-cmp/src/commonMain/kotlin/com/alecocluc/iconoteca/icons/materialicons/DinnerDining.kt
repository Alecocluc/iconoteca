package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Filled.DinnerDining: ImageVector
    get() {
        if (_DinnerDining != null) {
            return _DinnerDining!!
        }
        _DinnerDining = ImageVector.Builder(
            name = "DinnerDining",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 19f)
                horizontalLineToRelative(20f)
                lineToRelative(-2f, 2f)
                horizontalLineTo(4f)
                lineToRelative(-2f, -2f)
                close()
                moveTo(5f, 6f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineTo(5f)
                verticalLineTo(6f)
                close()
                moveToRelative(0f, -2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineTo(5f)
                verticalLineTo(4f)
                close()
                moveToRelative(4f, 0f)
                verticalLineToRelative(1f)
                horizontalLineTo(7f)
                verticalLineTo(4f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineTo(7f)
                verticalLineTo(6f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(-3f, 8.23f)
                curveToRelative(-0.36f, 0.11f, -0.69f, 0.28f, -1f, 0.47f)
                verticalLineTo(8f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(7.23f)
                close()
                moveToRelative(-2f, 1.29f)
                curveToRelative(-0.38f, 0.44f, -0.68f, 0.93f, -0.84f, 1.48f)
                horizontalLineToRelative(16.82f)
                curveToRelative(0.01f, -0.16f, 0.03f, -0.33f, 0.03f, -0.5f)
                arcToRelative(5.497f, 5.497f, 0f, false, false, -10.58f, -2.1f)
                curveToRelative(-0.59f, -0.25f, -1.24f, -0.4f, -1.93f, -0.4f)
                curveToRelative(-0.17f, 0f, -0.33f, 0.02f, -0.5f, 0.04f)
                verticalLineTo(8f)
                horizontalLineToRelative(2f)
                curveToRelative(1.03f, 0.06f, 1.9f, -0.96f, 2f, -2f)
                horizontalLineToRelative(10f)
                verticalLineTo(5f)
                horizontalLineTo(11f)
                curveToRelative(-0.1f, -1.05f, -0.97f, -1.97f, -2f, -2f)
                horizontalLineTo(3f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineTo(3f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                horizontalLineTo(3f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(8.52f)
                close()
            }
        }.build()
        return _DinnerDining!!
    }

@Suppress("ObjectPropertyName")
private var _DinnerDining: ImageVector? = null
