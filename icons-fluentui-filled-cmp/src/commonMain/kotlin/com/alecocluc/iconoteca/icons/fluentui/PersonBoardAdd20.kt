package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonBoardAdd20: ImageVector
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
                moveTo(6f, 3f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(3.02f)
                arcToRelative(5.57f, 5.57f, 0f, false, true, 0.27f, -2.25f)
                horizontalLineToRelative(-0.3f)
                curveToRelative(-3.35f, 0f, -3.49f, -1.93f, -3.49f, -2.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(5f)
                curveToRelative(0.26f, 0f, 0.5f, 0.1f, 0.68f, 0.26f)
                arcTo(5.48f, 5.48f, 0f, false, true, 15f, 9.02f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                close()
                moveToRelative(4.75f, 3.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, -3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 3.5f, 0f)
                close()
                moveTo(5.76f, 16f)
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
