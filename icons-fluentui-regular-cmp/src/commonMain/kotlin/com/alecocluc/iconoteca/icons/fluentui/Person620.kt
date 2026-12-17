package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Person620: ImageVector
    get() {
        if (_Person620 != null) {
            return _Person620!!
        }
        _Person620 = ImageVector.Builder(
            name = "Person620",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 6f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(4f, -3f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveTo(3f, 13f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(9.05f)
                curveToRelative(-0.3f, 0.29f, -0.54f, 0.63f, -0.71f, 1f)
                horizontalLineTo(5f)
                arcTo(1f, 1f, 0f, false, false, 4f, 13f)
                curveToRelative(0f, 1.3f, 0.62f, 2.28f, 1.67f, 2.95f)
                arcTo(8.16f, 8.16f, 0f, false, false, 10f, 17f)
                curveToRelative(1.1f, 0f, 2.13f, -0.15f, 3f, -0.43f)
                curveToRelative(0f, 0.34f, 0.06f, 0.68f, 0.16f, 1f)
                curveToRelative(-0.96f, 0.29f, -2.03f, 0.43f, -3.16f, 0.43f)
                arcToRelative(9.14f, 9.14f, 0f, false, true, -4.87f, -1.2f)
                arcTo(4.35f, 4.35f, 0f, false, true, 3f, 13f)
                close()
                moveToRelative(12f, 0.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.63f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.74f, -0.65f)
                arcTo(2.5f, 2.5f, 0f, false, false, 14f, 13.5f)
                verticalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 1f, -2f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(1.5f, 4.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
            }
        }.build()
        return _Person620!!
    }

@Suppress("ObjectPropertyName")
private var _Person620: ImageVector? = null
