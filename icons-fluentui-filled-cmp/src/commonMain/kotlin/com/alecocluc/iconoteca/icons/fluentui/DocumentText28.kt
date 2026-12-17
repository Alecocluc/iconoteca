package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentText28: ImageVector
    get() {
        if (_DocumentText28 != null) {
            return _DocumentText28!!
        }
        _DocumentText28 = ImageVector.Builder(
            name = "DocumentText28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 10f)
                verticalLineTo(2f)
                horizontalLineTo(6.4f)
                arcTo(2.4f, 2.4f, 0f, false, false, 4f, 4.4f)
                verticalLineToRelative(19.2f)
                arcTo(2.4f, 2.4f, 0f, false, false, 6.4f, 26f)
                horizontalLineToRelative(15.2f)
                arcToRelative(2.4f, 2.4f, 0f, false, false, 2.4f, -2.4f)
                verticalLineTo(12f)
                horizontalLineToRelative(-8f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
                moveToRelative(-4.75f, 4.5f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(-0.75f, 3.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(0.75f, 2.25f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveTo(15.5f, 10f)
                verticalLineTo(2.48f)
                curveToRelative(0.1f, 0.06f, 0.18f, 0.14f, 0.26f, 0.22f)
                lineToRelative(7.43f, 7.43f)
                curveToRelative(0.12f, 0.12f, 0.22f, 0.24f, 0.31f, 0.37f)
                horizontalLineTo(16f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _DocumentText28!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentText28: ImageVector? = null
