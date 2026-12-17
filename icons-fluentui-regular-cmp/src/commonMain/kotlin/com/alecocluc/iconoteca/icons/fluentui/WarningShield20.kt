package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WarningShield20: ImageVector
    get() {
        if (_WarningShield20 != null) {
            return _WarningShield20!!
        }
        _WarningShield20 = ImageVector.Builder(
            name = "WarningShield20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.12f, 10.96f)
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
                moveToRelative(-7.75f, -7.4f)
                arcToRelative(3f, 3f, 0f, false, true, 5.26f, 0f)
                lineToRelative(3.51f, 6.4f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, -1.16f, -0.05f)
                lineToRelative(-3.23f, -5.87f)
                arcToRelative(2f, 2f, 0f, false, false, -3.5f, 0f)
                lineToRelative(-5.5f, 10f)
                arcTo(2f, 2f, 0f, false, false, 4.5f, 17f)
                horizontalLineToRelative(6.96f)
                curveToRelative(0.18f, 0.38f, 0.4f, 0.71f, 0.65f, 1f)
                horizontalLineToRelative(-7.6f)
                arcToRelative(3f, 3f, 0f, false, true, -2.63f, -4.44f)
                lineToRelative(5.49f, -10f)
                close()
                moveTo(10f, 12.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(0f, -6.25f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(7f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _WarningShield20!!
    }

@Suppress("ObjectPropertyName")
private var _WarningShield20: ImageVector? = null
