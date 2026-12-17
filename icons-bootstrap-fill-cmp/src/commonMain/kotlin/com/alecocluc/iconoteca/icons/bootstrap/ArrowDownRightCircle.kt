package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Fill.ArrowDownRightCircle: ImageVector
    get() {
        if (_ArrowDownRightCircle != null) {
            return _ArrowDownRightCircle!!
        }
        _ArrowDownRightCircle = ImageVector.Builder(
            name = "ArrowDownRightCircle",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 8f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                arcTo(8f, 8f, 0f, false, true, 0f, 8f)
                moveToRelative(5.904f, -2.803f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.707f, 0.707f)
                lineTo(9.293f, 10f)
                horizontalLineTo(6.525f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(10.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(6.525f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2.768f)
                close()
            }
        }.build()
        return _ArrowDownRightCircle!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownRightCircle: ImageVector? = null
