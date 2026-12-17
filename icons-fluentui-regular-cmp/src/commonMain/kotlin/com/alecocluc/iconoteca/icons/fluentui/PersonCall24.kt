package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonCall24: ImageVector
    get() {
        if (_PersonCall24 != null) {
            return _PersonCall24!!
        }
        _PersonCall24 = ImageVector.Builder(
            name = "PersonCall24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.38f, 15.5f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -0.23f, -1.5f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 14f, 4f, 15f, 4f, 16.25f)
                verticalLineToRelative(0.58f)
                curveToRelative(0f, 0.89f, 0.32f, 1.75f, 0.9f, 2.43f)
                curveTo(6.47f, 21.1f, 8.85f, 22f, 12f, 22f)
                arcToRelative(15f, 15f, 0f, false, false, 1.13f, -0.04f)
                arcToRelative(2.26f, 2.26f, 0f, false, true, 0f, -1.5f)
                curveToRelative(-0.36f, 0.03f, -0.74f, 0.04f, -1.13f, 0.04f)
                curveToRelative(-2.74f, 0f, -4.7f, -0.74f, -5.96f, -2.21f)
                curveToRelative(-0.34f, -0.41f, -0.54f, -0.93f, -0.54f, -1.46f)
                verticalLineToRelative(-0.58f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(11.13f)
                close()
                moveTo(12f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveTo(18.2f, 14f)
                lineToRelative(0.47f, -1.21f)
                curveToRelative(0.24f, -0.61f, 0.92f, -0.93f, 1.55f, -0.73f)
                lineToRelative(0.43f, 0.14f)
                curveToRelative(0.72f, 0.24f, 1.32f, 0.8f, 1.35f, 1.57f)
                curveToRelative(0.1f, 3.11f, -2.48f, 7.58f, -5.22f, 9.06f)
                curveToRelative(-0.67f, 0.36f, -1.46f, 0.12f, -2.03f, -0.4f)
                lineToRelative(-0.34f, -0.3f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.14f, -1.7f)
                lineToRelative(0.8f, -1.02f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, 1.22f, -0.42f)
                lineToRelative(1.3f, 0.32f)
                arcToRelative(3.78f, 3.78f, 0f, false, false, 1.77f, -3.08f)
                lineToRelative(-0.92f, -0.96f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, -0.25f, -1.28f)
                close()
            }
        }.build()
        return _PersonCall24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCall24: ImageVector? = null
