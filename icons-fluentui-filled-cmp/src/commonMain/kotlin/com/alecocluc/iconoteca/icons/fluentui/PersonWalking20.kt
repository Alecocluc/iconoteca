package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonWalking20: ImageVector
    get() {
        if (_PersonWalking20 != null) {
            return _PersonWalking20!!
        }
        _PersonWalking20 = ImageVector.Builder(
            name = "PersonWalking20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 6f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveToRelative(-2.52f, 0.18f)
                curveToRelative(0.26f, -0.05f, 0.52f, 0.07f, 0.73f, 0.23f)
                arcToRelative(2.99f, 2.99f, 0f, false, false, 2.7f, 0.45f)
                arcToRelative(0.95f, 0.95f, 0f, false, true, 0.52f, -0.05f)
                curveToRelative(0.46f, 0.11f, 0.89f, 0.37f, 1.2f, 0.75f)
                lineToRelative(1.26f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.23f, 0.16f)
                lineToRelative(1.02f, 0.34f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.78f, 2.37f)
                lineToRelative(-1.5f, -0.5f)
                curveToRelative(-0.22f, -0.07f, -0.42f, -0.2f, -0.57f, -0.38f)
                lineToRelative(-0.49f, -0.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.86f, 0.17f)
                lineToRelative(-0.15f, 0.44f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.06f, 0.44f)
                lineToRelative(1.05f, 1.6f)
                curveToRelative(0.2f, 0.3f, 0.33f, 0.66f, 0.37f, 1.03f)
                lineToRelative(0.22f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.49f, 0.22f)
                lineToRelative(-0.2f, -2.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.09f, -0.24f)
                lineToRelative(-0.72f, -1.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.88f, 0.08f)
                lineTo(7.4f, 17.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.3f, -1f)
                lineTo(7.96f, 9.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.58f, -0.69f)
                lineToRelative(-0.12f, 0.03f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.17f, 0.15f)
                lineToRelative(-0.5f, 1.13f)
                lineToRelative(-0.01f, 0.03f)
                lineToRelative(-0.45f, 0.94f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.26f, -1.08f)
                lineToRelative(0.44f, -0.92f)
                lineToRelative(0.5f, -1.12f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 1.87f, -1.56f)
                lineToRelative(1.73f, -0.4f)
                curveToRelative(0.02f, -0.02f, 0.05f, -0.02f, 0.07f, -0.03f)
                close()
            }
        }.build()
        return _PersonWalking20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonWalking20: ImageVector? = null
