package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShieldPersonAdd20: ImageVector
    get() {
        if (_ShieldPersonAdd20 != null) {
            return _ShieldPersonAdd20!!
        }
        _ShieldPersonAdd20 = ImageVector.Builder(
            name = "ShieldPersonAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.28f, 2.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.56f, 0f)
                arcToRelative(15.05f, 15.05f, 0f, false, true, -6.3f, 2.43f)
                arcTo(0.5f, 0.5f, 0f, false, false, 3f, 5f)
                verticalLineToRelative(4.5f)
                curveToRelative(0f, 3.9f, 2.3f, 6.73f, 6.82f, 8.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.36f, 0f)
                lineToRelative(0.04f, -0.02f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -0.74f, -1.2f)
                curveTo(5.8f, 15.15f, 4f, 12.75f, 4f, 9.5f)
                verticalLineTo(5.43f)
                arcToRelative(15.97f, 15.97f, 0f, false, false, 5.6f, -2.08f)
                lineToRelative(0.4f, -0.25f)
                lineToRelative(0.4f, 0.25f)
                arcTo(15.97f, 15.97f, 0f, false, false, 16f, 5.43f)
                verticalLineTo(9.2f)
                curveToRelative(0.35f, 0.1f, 0.68f, 0.23f, 1f, 0.39f)
                verticalLineTo(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.43f, -0.5f)
                arcToRelative(15.05f, 15.05f, 0f, false, true, -6.3f, -2.42f)
                close()
                moveTo(9f, 14.42f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, 1.73f, -3.92f)
                horizontalLineTo(8f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                curveToRelative(0f, 1.07f, 0.73f, 2.13f, 2.5f, 2.42f)
                close()
                moveToRelative(3f, -6.92f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(7f, 7f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(14f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(15f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _ShieldPersonAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldPersonAdd20: ImageVector? = null
