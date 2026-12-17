package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonPasskey28: ImageVector
    get() {
        if (_PersonPasskey28 != null) {
            return _PersonPasskey28!!
        }
        _PersonPasskey28 = ImageVector.Builder(
            name = "PersonPasskey28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.14f, 23.07f)
                verticalLineToRelative(1.7f)
                arcTo(14.51f, 14.51f, 0f, false, true, 14f, 26f)
                curveToRelative(-5.79f, 0f, -10f, -2.57f, -10f, -6.29f)
                verticalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(10.86f)
                curveToRelative(0f, 0.52f, 0.08f, 1.03f, 0.22f, 1.5f)
                horizontalLineTo(7f)
                curveToRelative(-0.78f, 0f, -1.42f, 0.6f, -1.5f, 1.36f)
                verticalLineToRelative(0.85f)
                curveToRelative(0f, 2.68f, 3.39f, 4.79f, 8.5f, 4.79f)
                curveToRelative(2.52f, 0f, 4.65f, -0.55f, 6.14f, -1.43f)
                close()
                moveTo(14f, 2f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
                moveToRelative(10.14f, 16.33f)
                arcToRelative(4f, 4f, 0f, true, false, -2.85f, -0.21f)
                verticalLineToRelative(6.68f)
                curveToRelative(0f, 0.15f, 0.06f, 0.3f, 0.16f, 0.4f)
                lineToRelative(1.13f, 1.13f)
                curveToRelative(0.23f, 0.23f, 0.6f, 0.22f, 0.82f, -0.02f)
                lineToRelative(2.09f, -2.26f)
                curveToRelative(0.2f, -0.23f, 0.2f, -0.58f, -0.02f, -0.8f)
                lineToRelative(-1.33f, -1.32f)
                lineToRelative(1.31f, -1.31f)
                arcToRelative(0.57f, 0.57f, 0f, false, false, 0f, -0.81f)
                lineTo(24.15f, 20f)
                verticalLineToRelative(-0.17f)
                close()
                moveTo(24f, 15f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
        }.build()
        return _PersonPasskey28!!
    }

@Suppress("ObjectPropertyName")
private var _PersonPasskey28: ImageVector? = null
