package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonShield16: ImageVector
    get() {
        if (_PersonShield16 != null) {
            return _PersonShield16!!
        }
        _PersonShield16 = ImageVector.Builder(
            name = "PersonShield16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.12f, 6.59f)
                curveToRelative(0.2f, -0.2f, 0.56f, -0.2f, 0.76f, 0f)
                curveToRelative(0.5f, 0.48f, 1.48f, 1.25f, 2.68f, 1.41f)
                curveToRelative(0.24f, 0.03f, 0.44f, 0.21f, 0.44f, 0.44f)
                verticalLineToRelative(2.11f)
                curveToRelative(0f, 2.84f, -2.78f, 3.87f, -3.39f, 4.06f)
                arcToRelative(0.37f, 0.37f, 0f, false, true, -0.22f, 0f)
                curveToRelative(-0.6f, -0.2f, -3.39f, -1.22f, -3.39f, -4.06f)
                verticalLineTo(8.44f)
                curveToRelative(0f, -0.23f, 0.2f, -0.4f, 0.44f, -0.44f)
                arcToRelative(5.07f, 5.07f, 0f, false, false, 2.68f, -1.41f)
                close()
                moveTo(7.08f, 8f)
                curveToRelative(-0.05f, 0.14f, -0.08f, 0.28f, -0.08f, 0.44f)
                verticalLineTo(9f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.44f, 1.43f, 3f, 4f, 3f)
                curveToRelative(0.23f, 0f, 0.45f, -0.01f, 0.67f, -0.04f)
                curveToRelative(0.2f, 0.34f, 0.44f, 0.64f, 0.7f, 0.9f)
                curveToRelative(-0.42f, 0.09f, -0.88f, 0.14f, -1.37f, 0.14f)
                curveToRelative(-3.14f, 0f, -5f, -2.03f, -5f, -4f)
                verticalLineToRelative(-0.5f)
                curveTo(2f, 8.67f, 2.67f, 8f, 3.5f, 8f)
                horizontalLineToRelative(3.58f)
                close()
                moveTo(7f, 1.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 7f, 7f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
                moveToRelative(0f, 1f)
                arcTo(1.75f, 1.75f, 0f, true, false, 7f, 6f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, -3.5f)
                close()
            }
        }.build()
        return _PersonShield16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonShield16: ImageVector? = null
