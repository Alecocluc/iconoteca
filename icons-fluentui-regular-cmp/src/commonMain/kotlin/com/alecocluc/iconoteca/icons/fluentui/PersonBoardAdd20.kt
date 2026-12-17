package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonBoardAdd20: ImageVector
    get() {
        if (_PersonBoardAdd20 != null) {
            return _PersonBoardAdd20!!
        }
        _PersonBoardAdd20 = ImageVector.Builder(
            name = "PersonBoardAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 8.5f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 2f)
                close()
                moveTo(6.5f, 9f)
                curveTo(5.67f, 9f, 5f, 9.67f, 5f, 10.5f)
                curveToRelative(0f, 0.33f, 0.04f, 1.05f, 0.62f, 1.68f)
                curveToRelative(0.59f, 0.63f, 1.63f, 1.07f, 3.38f, 1.07f)
                horizontalLineToRelative(0.14f)
                curveToRelative(0.08f, -0.35f, 0.2f, -0.7f, 0.35f, -1.01f)
                lineToRelative(-0.5f, 0.01f)
                curveToRelative(-1.6f, 0f, -2.3f, -0.4f, -2.63f, -0.75f)
                arcToRelative(1.41f, 1.41f, 0f, false, true, -0.36f, -1f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4.84f)
                curveToRelative(0.35f, -0.25f, 0.74f, -0.46f, 1.15f, -0.62f)
                arcTo(1.5f, 1.5f, 0f, false, false, 11.5f, 9f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(6f, 14f)
                horizontalLineToRelative(3.02f)
                arcToRelative(5.57f, 5.57f, 0f, false, false, 0f, 1f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(3.02f)
                arcToRelative(5.57f, 5.57f, 0f, false, false, -1f, 0f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                close()
                moveToRelative(-0.24f, 2f)
                horizontalLineToRelative(3.45f)
                curveToRelative(0.1f, 0.35f, 0.23f, 0.68f, 0.39f, 1f)
                horizontalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, true, -2.24f, -1f)
                close()
                moveTo(17f, 8f)
                verticalLineToRelative(1.6f)
                curveToRelative(-0.32f, -0.16f, -0.65f, -0.3f, -1f, -0.4f)
                verticalLineTo(5.77f)
                arcTo(3f, 3f, 0f, false, true, 17f, 8f)
                close()
                moveToRelative(2f, 6.5f)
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
        return _PersonBoardAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonBoardAdd20: ImageVector? = null
