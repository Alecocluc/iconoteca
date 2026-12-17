package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.SearchShield20: ImageVector
    get() {
        if (_SearchShield20 != null) {
            return _SearchShield20!!
        }
        _SearchShield20 = ImageVector.Builder(
            name = "SearchShield20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.12f, 10.04f)
                curveToRelative(0.2f, -0.2f, 0.56f, -0.2f, 0.76f, 0f)
                curveToRelative(0.5f, 0.48f, 1.48f, 1.25f, 2.68f, 1.4f)
                curveToRelative(0.24f, 0.04f, 0.44f, 0.22f, 0.44f, 0.45f)
                verticalLineToRelative(2.1f)
                curveToRelative(0f, 2.85f, -2.78f, 3.88f, -3.39f, 4.07f)
                arcToRelative(0.37f, 0.37f, 0f, false, true, -0.22f, 0f)
                curveTo(4.79f, 17.86f, 2f, 16.84f, 2f, 14f)
                verticalLineToRelative(-2.11f)
                curveToRelative(0f, -0.23f, 0.2f, -0.41f, 0.44f, -0.44f)
                arcToRelative(5.07f, 5.07f, 0f, false, false, 2.68f, -1.41f)
                close()
                moveTo(9.5f, 3f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 4.94f, 10.73f)
                lineToRelative(3.41f, 3.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.63f, 0.76f)
                lineToRelative(-0.07f, -0.06f)
                lineToRelative(-3.42f, -3.41f)
                arcTo(6.47f, 6.47f, 0f, false, true, 9.57f, 16f)
                curveToRelative(0.15f, -0.31f, 0.26f, -0.65f, 0.33f, -1.02f)
                arcTo(5.47f, 5.47f, 0f, false, false, 15f, 9.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                verticalLineToRelative(0.17f)
                curveToRelative(-0.27f, 0.22f, -0.6f, 0.43f, -0.96f, 0.58f)
                curveTo(3.02f, 10f, 3f, 9.75f, 3f, 9.5f)
                arcTo(6.5f, 6.5f, 0f, false, true, 9.5f, 3f)
                close()
            }
        }.build()
        return _SearchShield20!!
    }

@Suppress("ObjectPropertyName")
private var _SearchShield20: ImageVector? = null
