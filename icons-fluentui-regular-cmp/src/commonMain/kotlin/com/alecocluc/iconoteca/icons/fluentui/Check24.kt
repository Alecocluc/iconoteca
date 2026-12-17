package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Check24: ImageVector
    get() {
        if (_Check24 != null) {
            return _Check24!!
        }
        _Check24 = ImageVector.Builder(
            name = "Check24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.78f, 5.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-7.5f, 7.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(7.5f, -7.5f)
                close()
                moveToRelative(0.17f, 1.25f)
                curveToRelative(0.03f, 0.17f, 0.05f, 0.34f, 0.05f, 0.52f)
                verticalLineToRelative(6.9f)
                curveToRelative(0f, 1.4f, -1.14f, 2.55f, -2.55f, 2.55f)
                horizontalLineTo(4.55f)
                arcTo(2.55f, 2.55f, 0f, false, true, 2f, 14.45f)
                verticalLineToRelative(-6.9f)
                curveTo(2f, 6.15f, 3.14f, 5f, 4.55f, 5f)
                horizontalLineToRelative(14.48f)
                lineToRelative(-1.5f, 1.5f)
                horizontalLineTo(4.55f)
                curveToRelative(-0.58f, 0f, -1.05f, 0.47f, -1.05f, 1.05f)
                verticalLineToRelative(6.9f)
                curveToRelative(0f, 0.58f, 0.47f, 1.05f, 1.05f, 1.05f)
                horizontalLineToRelative(14.9f)
                curveToRelative(0.58f, 0f, 1.05f, -0.47f, 1.05f, -1.05f)
                verticalLineTo(8.47f)
                lineToRelative(1.45f, -1.44f)
                close()
                moveTo(4.5f, 9.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(0f, 3.5f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _Check24!!
    }

@Suppress("ObjectPropertyName")
private var _Check24: ImageVector? = null
