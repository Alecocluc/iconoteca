package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonShield20: ImageVector
    get() {
        if (_PersonShield20 != null) {
            return _PersonShield20!!
        }
        _PersonShield20 = ImageVector.Builder(
            name = "PersonShield20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.3f, 11f)
                curveToRelative(-0.18f, 0.22f, -0.3f, 0.5f, -0.3f, 0.81f)
                verticalLineTo(12f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                curveToRelative(0f, 1.3f, 0.62f, 2.28f, 1.67f, 2.95f)
                arcTo(8.16f, 8.16f, 0f, false, false, 9f, 17f)
                curveToRelative(0.71f, 0f, 1.38f, -0.06f, 2f, -0.18f)
                curveToRelative(0.25f, 0.3f, 0.52f, 0.57f, 0.8f, 0.8f)
                lineToRelative(0.04f, 0.03f)
                curveTo(10.96f, 17.9f, 10f, 18f, 9f, 18f)
                arcToRelative(9.14f, 9.14f, 0f, false, true, -4.87f, -1.2f)
                arcTo(4.35f, 4.35f, 0f, false, true, 2f, 13f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(6.3f)
                close()
                moveToRelative(3.82f, -1.04f)
                curveToRelative(0.2f, -0.19f, 0.56f, -0.19f, 0.76f, 0f)
                curveToRelative(0.5f, 0.49f, 1.48f, 1.26f, 2.68f, 1.41f)
                curveToRelative(0.24f, 0.04f, 0.44f, 0.22f, 0.44f, 0.44f)
                verticalLineToRelative(2.11f)
                curveToRelative(0f, 2.84f, -2.78f, 3.87f, -3.39f, 4.06f)
                arcToRelative(0.37f, 0.37f, 0f, false, true, -0.22f, 0f)
                curveToRelative(-0.6f, -0.19f, -3.39f, -1.22f, -3.39f, -4.06f)
                verticalLineToRelative(-2.1f)
                curveToRelative(0f, -0.23f, 0.2f, -0.41f, 0.44f, -0.45f)
                arcToRelative(5.07f, 5.07f, 0f, false, false, 2.68f, -1.4f)
                close()
                moveTo(9f, 2f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
            }
        }.build()
        return _PersonShield20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonShield20: ImageVector? = null
