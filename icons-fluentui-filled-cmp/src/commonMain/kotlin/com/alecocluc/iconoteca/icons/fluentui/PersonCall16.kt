package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonCall16: ImageVector
    get() {
        if (_PersonCall16 != null) {
            return _PersonCall16!!
        }
        _PersonCall16 = ImageVector.Builder(
            name = "PersonCall16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.57f, 11.98f)
                arcToRelative(2.2f, 2.2f, 0f, false, false, -0.52f, 1.96f)
                curveTo(4.5f, 13.57f, 3f, 11.76f, 3f, 10f)
                verticalLineToRelative(-0.5f)
                curveTo(3f, 8.67f, 3.67f, 8f, 4.5f, 8f)
                horizontalLineToRelative(6.02f)
                curveToRelative(0.02f, 0.48f, 0.22f, 0.95f, 0.59f, 1.3f)
                lineToRelative(0.51f, 0.51f)
                curveToRelative(-0.1f, 0.44f, -0.33f, 0.81f, -0.7f, 1.12f)
                lineToRelative(-0.8f, -0.18f)
                curveToRelative(-0.72f, -0.18f, -1.5f, 0.06f, -2f, 0.62f)
                lineToRelative(-0.55f, 0.61f)
                close()
                moveTo(8f, 1.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 8f, 7f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
                moveToRelative(3.58f, 6.08f)
                lineToRelative(0.29f, -0.75f)
                arcToRelative(1.32f, 1.32f, 0f, false, true, 1.74f, -0.73f)
                lineToRelative(0.39f, 0.17f)
                curveToRelative(0.47f, 0.2f, 0.86f, 0.57f, 0.94f, 1.06f)
                curveToRelative(0.46f, 2.73f, -1.9f, 6.6f, -4.63f, 7.59f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, -1.44f, -0.25f)
                lineToRelative(-0.35f, -0.23f)
                curveToRelative(-0.6f, -0.41f, -0.7f, -1.24f, -0.2f, -1.79f)
                lineToRelative(0.54f, -0.6f)
                curveToRelative(0.26f, -0.3f, 0.66f, -0.42f, 1.04f, -0.33f)
                lineToRelative(1.22f, 0.29f)
                curveToRelative(0.97f, -0.6f, 1.5f, -1.46f, 1.56f, -2.56f)
                lineToRelative(-0.88f, -0.86f)
                arcToRelative(0.94f, 0.94f, 0f, false, true, -0.22f, -1f)
                close()
            }
        }.build()
        return _PersonCall16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCall16: ImageVector? = null
