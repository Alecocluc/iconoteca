package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Balloon24: ImageVector
    get() {
        if (_Balloon24 != null) {
            return _Balloon24!!
        }
        _Balloon24 = ImageVector.Builder(
            name = "Balloon24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.02f, 5.66f)
                curveToRelative(0.1f, -0.4f, 0.5f, -0.65f, 0.9f, -0.55f)
                arcToRelative(4f, 4f, 0f, false, true, 2.97f, 2.96f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.46f, 0.35f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -1.85f, -1.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.56f, -0.9f)
                close()
                moveTo(5f, 9f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                curveToRelative(0f, 2.03f, -0.67f, 4.24f, -1.85f, 5.96f)
                arcToRelative(6.58f, 6.58f, 0f, false, true, -4.4f, 2.99f)
                verticalLineToRelative(0.3f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.25f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(13.5f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-0.3f)
                arcToRelative(6.58f, 6.58f, 0f, false, true, -4.4f, -3f)
                arcTo(10.88f, 10.88f, 0f, false, true, 5f, 9f)
                close()
                moveToRelative(7f, -5.5f)
                arcTo(5.5f, 5.5f, 0f, false, false, 6.5f, 9f)
                curveToRelative(0f, 1.73f, 0.58f, 3.64f, 1.59f, 5.1f)
                curveToRelative(1f, 1.47f, 2.36f, 2.4f, 3.91f, 2.4f)
                curveToRelative(1.55f, 0f, 2.9f, -0.93f, 3.91f, -2.4f)
                arcTo(9.38f, 9.38f, 0f, false, false, 17.5f, 9f)
                arcTo(5.5f, 5.5f, 0f, false, false, 12f, 3.5f)
                close()
            }
        }.build()
        return _Balloon24!!
    }

@Suppress("ObjectPropertyName")
private var _Balloon24: ImageVector? = null
