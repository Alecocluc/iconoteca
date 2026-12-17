package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Camunda: ImageVector
    get() {
        if (_Camunda != null) {
            return _Camunda!!
        }
        _Camunda = ImageVector.Builder(
            name = "Camunda",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.327f, 0f)
                arcTo(3.327f, 3.327f, 0f, false, false, 0f, 3.326f)
                verticalLineToRelative(17.348f)
                arcTo(3.327f, 3.327f, 0f, false, false, 3.327f, 24f)
                horizontalLineToRelative(17.347f)
                arcTo(3.326f, 3.326f, 0f, false, false, 24f, 20.674f)
                verticalLineTo(3.326f)
                arcTo(3.326f, 3.326f, 0f, false, false, 20.674f, 0f)
                horizontalLineTo(3.327f)
                close()
                moveToRelative(8.687f, 3.307f)
                curveToRelative(1.875f, 0f, 2.84f, 1.105f, 2.84f, 3.049f)
                verticalLineToRelative(1.175f)
                horizontalLineTo(13.05f)
                verticalLineTo(6.23f)
                curveToRelative(0f, -0.867f, -0.392f, -1.203f, -0.994f, -1.203f)
                curveToRelative(-0.615f, -0.014f, -0.993f, 0.322f, -0.993f, 1.189f)
                verticalLineToRelative(6.56f)
                curveToRelative(0f, 0.867f, 0.392f, 1.175f, 0.993f, 1.175f)
                curveToRelative(0.616f, 0f, 0.994f, -0.308f, 0.994f, -1.175f)
                verticalLineToRelative(-1.734f)
                horizontalLineToRelative(1.804f)
                verticalLineToRelative(1.608f)
                curveToRelative(-0.014f, 1.945f, -0.979f, 3.049f, -2.854f, 3.049f)
                curveToRelative(-1.874f, 0f, -2.839f, -1.119f, -2.839f, -3.035f)
                verticalLineTo(6.356f)
                curveToRelative(0.014f, -1.944f, 0.979f, -3.049f, 2.853f, -3.049f)
                close()
                moveTo(9.161f, 17.476f)
                horizontalLineToRelative(5.693f)
                verticalLineToRelative(3.217f)
                horizontalLineTo(9.161f)
                verticalLineToRelative(-3.217f)
                close()
            }
        }.build()
        return _Camunda!!
    }

@Suppress("ObjectPropertyName")
private var _Camunda: ImageVector? = null
