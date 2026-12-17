package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonShield32: ImageVector
    get() {
        if (_PersonShield32 != null) {
            return _PersonShield32!!
        }
        _PersonShield32 = ImageVector.Builder(
            name = "PersonShield32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.3f, 15.77f)
                arcToRelative(1.08f, 1.08f, 0f, false, true, 1.4f, 0f)
                curveToRelative(0.95f, 0.88f, 2.76f, 2.3f, 4.99f, 2.58f)
                curveToRelative(0.44f, 0.06f, 0.81f, 0.4f, 0.81f, 0.8f)
                verticalLineToRelative(3.88f)
                curveToRelative(0f, 5.2f, -5.17f, 7.09f, -6.29f, 7.44f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, -0.42f, 0f)
                curveToRelative(-1.12f, -0.35f, -6.29f, -2.24f, -6.29f, -7.44f)
                verticalLineToRelative(-3.87f)
                curveToRelative(0f, -0.42f, 0.37f, -0.75f, 0.81f, -0.8f)
                curveToRelative(2.23f, -0.3f, 4.04f, -1.7f, 4.98f, -2.6f)
                close()
                moveTo(15.31f, 18f)
                curveToRelative(-0.16f, 0.26f, -0.27f, 0.56f, -0.3f, 0.9f)
                lineToRelative(-0.02f, 0.26f)
                verticalLineToRelative(4.17f)
                arcToRelative(8.45f, 8.45f, 0f, false, false, 3.28f, 6.4f)
                lineToRelative(0.13f, 0.1f)
                curveToRelative(-0.78f, 0.11f, -1.59f, 0.17f, -2.41f, 0.17f)
                curveToRelative(-3.2f, 0f, -6.14f, -0.82f, -8.32f, -2.2f)
                curveTo(5.52f, 26.41f, 4f, 24.4f, 4f, 22f)
                verticalLineToRelative(-0.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 7.5f, 18f)
                horizontalLineToRelative(7.82f)
                close()
                moveTo(16f, 2f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, -14f)
                close()
            }
        }.build()
        return _PersonShield32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonShield32: ImageVector? = null
