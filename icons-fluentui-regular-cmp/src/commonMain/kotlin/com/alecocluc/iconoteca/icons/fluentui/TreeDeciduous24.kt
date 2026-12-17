package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TreeDeciduous24: ImageVector
    get() {
        if (_TreeDeciduous24 != null) {
            return _TreeDeciduous24!!
        }
        _TreeDeciduous24 = ImageVector.Builder(
            name = "TreeDeciduous24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -4f, 2.82f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -3.37f, 5.24f)
                arcTo(4.25f, 4.25f, 0f, false, false, 6.5f, 18f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(18f)
                horizontalLineToRelative(3f)
                curveToRelative(0.06f, 0f, 0.12f, 0f, 0.18f, -0.02f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, 1.69f, -7.92f)
                arcTo(4.26f, 4.26f, 0f, false, false, 16f, 4.82f)
                arcTo(4.25f, 4.25f, 0f, false, false, 12f, 2f)
                close()
                moveToRelative(1f, 16f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.14f, -0.11f, 0.25f, -0.25f, 0.25f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.25f, -0.25f)
                verticalLineTo(18f)
                horizontalLineToRelative(2f)
                close()
                moveToRelative(-6.39f, -1.5f)
                horizontalLineToRelative(-0.06f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.73f, -5.34f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.43f, -1.02f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.37f, -3.89f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.7f, -0.59f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 5.37f, 0f)
                curveToRelative(0.07f, 0.33f, 0.36f, 0.58f, 0.7f, 0.6f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 2.36f, 3.88f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.43f, 1.02f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.8f, 5.34f)
                horizontalLineTo(6.62f)
                close()
            }
        }.build()
        return _TreeDeciduous24!!
    }

@Suppress("ObjectPropertyName")
private var _TreeDeciduous24: ImageVector? = null
