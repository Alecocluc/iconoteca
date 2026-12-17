package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle328: ImageVector
    get() {
        if (_NumberCircle328 != null) {
            return _NumberCircle328!!
        }
        _NumberCircle328 = ImageVector.Builder(
            name = "NumberCircle328",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 14f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, 21f, 0f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, -21f, 0f)
                close()
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(-3.47f, 7.9f)
                curveToRelative(0.32f, 0.26f, 0.79f, 0.2f, 1.05f, -0.11f)
                arcToRelative(1.56f, 1.56f, 0f, false, true, 0.17f, -0.18f)
                curveToRelative(0.13f, -0.12f, 0.32f, -0.29f, 0.57f, -0.46f)
                curveToRelative(0.5f, -0.33f, 1.2f, -0.65f, 2.05f, -0.65f)
                curveToRelative(1.51f, 0f, 2.63f, 1.12f, 2.63f, 2.38f)
                curveToRelative(0f, 1.25f, -1.12f, 2.37f, -2.63f, 2.37f)
                horizontalLineToRelative(-1.12f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(1.12f)
                curveToRelative(1.51f, 0f, 2.63f, 1.12f, 2.63f, 2.38f)
                curveToRelative(0f, 1.25f, -1.12f, 2.37f, -2.63f, 2.37f)
                curveToRelative(-0.86f, 0f, -1.56f, -0.32f, -2.05f, -0.65f)
                arcToRelative(4.17f, 4.17f, 0f, false, true, -0.74f, -0.63f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.16f, 0.94f)
                verticalLineToRelative(0.01f)
                lineToRelative(0.02f, 0.02f)
                arcToRelative(3.36f, 3.36f, 0f, false, false, 0.27f, 0.28f)
                arcTo(5.17f, 5.17f, 0f, false, false, 14.37f, 21f)
                curveToRelative(2.23f, 0f, 4.13f, -1.68f, 4.13f, -3.88f)
                curveToRelative(0f, -1.3f, -0.67f, -2.42f, -1.69f, -3.12f)
                arcToRelative(3.78f, 3.78f, 0f, false, false, 1.69f, -3.13f)
                curveTo(18.5f, 8.69f, 16.6f, 7f, 14.37f, 7f)
                arcToRelative(5.17f, 5.17f, 0f, false, false, -3.87f, 1.74f)
                lineToRelative(-0.06f, 0.07f)
                lineToRelative(-0.01f, 0.02f)
                horizontalLineToRelative(-0.01f)
                verticalLineToRelative(0.01f)
                curveToRelative(-0.26f, 0.32f, -0.21f, 0.8f, 0.1f, 1.06f)
                close()
            }
        }.build()
        return _NumberCircle328!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle328: ImageVector? = null
