package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.People24: ImageVector
    get() {
        if (_People24 != null) {
            return _People24!!
        }
        _People24 = ImageVector.Builder(
            name = "People24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 8f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveTo(8f, 4f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(7.5f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveTo(17f, 6f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveToRelative(-2.75f, 13.04f)
                curveToRelative(0.7f, 0.28f, 1.6f, 0.46f, 2.75f, 0.46f)
                curveToRelative(2.28f, 0f, 3.59f, -0.7f, 4.3f, -1.56f)
                arcToRelative(3.14f, 3.14f, 0f, false, false, 0.7f, -1.73f)
                verticalLineToRelative(-0.03f)
                curveToRelative(0f, -1.2f, -0.97f, -2.18f, -2.18f, -2.18f)
                horizontalLineTo(14.1f)
                curveToRelative(0.4f, 0.41f, 0.68f, 0.93f, 0.81f, 1.5f)
                horizontalLineToRelative(4.91f)
                arcToRelative(0.68f, 0.68f, 0f, false, true, 0.68f, 0.7f)
                lineToRelative(-0.04f, 0.18f)
                curveToRelative(-0.04f, 0.16f, -0.13f, 0.38f, -0.32f, 0.6f)
                curveTo(19.8f, 17.42f, 18.97f, 18f, 17f, 18f)
                curveToRelative(-0.98f, 0f, -1.67f, -0.15f, -2.17f, -0.34f)
                curveToRelative(-0.1f, 0.4f, -0.28f, 0.88f, -0.58f, 1.38f)
                close()
                moveTo(4.25f, 14f)
                curveTo(3.01f, 14f, 2f, 15f, 2f, 16.25f)
                verticalLineToRelative(0.28f)
                arcToRelative(2.07f, 2.07f, 0f, false, false, 0.01f, 0.2f)
                curveToRelative(0.02f, 0.14f, 0.04f, 0.32f, 0.1f, 0.53f)
                curveToRelative(0.09f, 0.42f, 0.29f, 0.98f, 0.68f, 1.55f)
                curveTo(3.61f, 19.97f, 5.17f, 21f, 8f, 21f)
                reflectiveCurveToRelative(4.39f, -1.03f, 5.2f, -2.2f)
                arcToRelative(4.48f, 4.48f, 0f, false, false, 0.8f, -2.27f)
                verticalLineToRelative(-0.28f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(-0.75f, 2.5f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(0.34f)
                lineToRelative(-0.06f, 0.33f)
                curveToRelative(-0.07f, 0.28f, -0.2f, 0.65f, -0.46f, 1.02f)
                curveToRelative(-0.5f, 0.71f, -1.56f, 1.56f, -3.98f, 1.56f)
                reflectiveCurveToRelative(-3.49f, -0.85f, -3.98f, -1.56f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, -0.52f, -1.43f)
                close()
            }
        }.build()
        return _People24!!
    }

@Suppress("ObjectPropertyName")
private var _People24: ImageVector? = null
