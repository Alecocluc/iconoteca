package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PenProhibited24: ImageVector
    get() {
        if (_PenProhibited24 != null) {
            return _PenProhibited24!!
        }
        _PenProhibited24 = ImageVector.Builder(
            name = "PenProhibited24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.9f, 3.05f)
                arcToRelative(3.58f, 3.58f, 0f, true, true, 5.05f, 5.06f)
                lineToRelative(-3.04f, 3.04f)
                arcToRelative(6.52f, 6.52f, 0f, false, false, -2f, -0.12f)
                lineToRelative(3.98f, -3.98f)
                arcToRelative(2.08f, 2.08f, 0f, false, false, -2.94f, -2.94f)
                lineTo(5f, 16.06f)
                arcToRelative(1.6f, 1.6f, 0f, false, false, -0.42f, 0.76f)
                lineToRelative(-0.82f, 3.42f)
                lineToRelative(3.42f, -0.81f)
                curveToRelative(0.29f, -0.07f, 0.55f, -0.22f, 0.76f, -0.43f)
                lineToRelative(2.09f, -2.09f)
                arcToRelative(6.57f, 6.57f, 0f, false, false, 0.12f, 2f)
                lineTo(9f, 20.06f)
                curveToRelative(-0.4f, 0.4f, -0.92f, 0.7f, -1.48f, 0.82f)
                lineToRelative(-4.6f, 1.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.9f, -0.9f)
                lineToRelative(1.1f, -4.6f)
                arcTo(3.1f, 3.1f, 0f, false, true, 3.94f, 15f)
                lineTo(15.9f, 3.05f)
                close()
                moveTo(22f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 11f, 0f)
                close()
                moveToRelative(-9.5f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 6.25f, -3.3f)
                lineToRelative(-5.56f, 5.55f)
                arcToRelative(3.98f, 3.98f, 0f, false, true, -0.69f, -2.25f)
                close()
                moveToRelative(4f, 4f)
                curveToRelative(-0.83f, 0f, -1.6f, -0.26f, -2.25f, -0.7f)
                lineToRelative(5.56f, -5.55f)
                arcToRelative(4f, 4f, 0f, false, true, -3.3f, 6.25f)
                close()
            }
        }.build()
        return _PenProhibited24!!
    }

@Suppress("ObjectPropertyName")
private var _PenProhibited24: ImageVector? = null
