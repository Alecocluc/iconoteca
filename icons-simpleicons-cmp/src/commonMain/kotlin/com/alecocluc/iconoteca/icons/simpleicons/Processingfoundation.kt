package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Processingfoundation: ImageVector
    get() {
        if (_Processingfoundation != null) {
            return _Processingfoundation!!
        }
        _Processingfoundation = ImageVector.Builder(
            name = "Processingfoundation",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.999f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcTo(12f, 12f, 0f, false, false, 12f, 0f)
                close()
                moveToRelative(1.183f, 5.255f)
                horizontalLineToRelative(0.048f)
                curveToRelative(3.273f, 0f, 5.247f, 1.48f, 5.247f, 4.103f)
                curveToRelative(0f, 2.727f, -1.974f, 4.536f, -5.295f, 4.669f)
                verticalLineToRelative(-1.742f)
                curveToRelative(1.837f, -0.11f, 2.801f, -1.061f, 2.801f, -2.744f)
                curveToRelative(0f, -1.498f, -0.957f, -2.442f, -2.8f, -2.516f)
                close()
                moveToRelative(-1.773f, 0.026f)
                lineToRelative(0.005f, 11.896f)
                curveToRelative(0.779f, 0.052f, 1.583f, 0.18f, 2.26f, 0.337f)
                lineToRelative(-0.269f, 1.324f)
                horizontalLineTo(6.788f)
                verticalLineToRelative(-1.324f)
                arcToRelative(14.96f, 14.96f, 0f, false, true, 2.26f, -0.337f)
                verticalLineTo(6.993f)
                arcToRelative(14.71f, 14.71f, 0f, false, true, -2.26f, -0.337f)
                verticalLineTo(5.33f)
                horizontalLineToRelative(2.26f)
                curveToRelative(0.64f, 0f, 1.469f, -0.028f, 2.361f, -0.05f)
                close()
            }
        }.build()
        return _Processingfoundation!!
    }

@Suppress("ObjectPropertyName")
private var _Processingfoundation: ImageVector? = null
