package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonError24: ImageVector
    get() {
        if (_PersonError24 != null) {
            return _PersonError24!!
        }
        _PersonError24 = ImageVector.Builder(
            name = "PersonError24",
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
                moveToRelative(-5.48f, 2f)
                curveToRelative(-0.3f, 0.46f, -0.53f, 0.97f, -0.7f, 1.5f)
                horizontalLineTo(4.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.9f)
                curveToRelative(0f, 0.66f, 0.29f, 1.29f, 0.79f, 1.71f)
                curveTo(5.55f, 19.94f, 7.44f, 20.5f, 10f, 20.5f)
                curveToRelative(0.6f, 0f, 1.16f, -0.03f, 1.69f, -0.09f)
                curveToRelative(0.25f, 0.5f, 0.56f, 0.96f, 0.93f, 1.38f)
                curveToRelative(-0.8f, 0.14f, -1.68f, 0.21f, -2.62f, 0.21f)
                curveToRelative(-2.89f, 0f, -5.13f, -0.66f, -6.69f, -2f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -1.3f, -2.84f)
                verticalLineToRelative(-0.91f)
                curveTo(2f, 15.01f, 3f, 14f, 4.24f, 14f)
                horizontalLineToRelative(7.77f)
                close()
                moveToRelative(5.48f, 5.88f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, 1.24f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0f, -1.25f)
                close()
                moveToRelative(0f, -5.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                close()
                moveTo(10f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
            }
        }.build()
        return _PersonError24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonError24: ImageVector? = null
