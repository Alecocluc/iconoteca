package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Windsurf: ImageVector
    get() {
        if (_Windsurf != null) {
            return _Windsurf!!
        }
        _Windsurf = ImageVector.Builder(
            name = "Windsurf",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.55f, 5.067f)
                curveToRelative(-1.2038f, -0.002f, -2.1806f, 0.973f, -2.1806f, 2.1765f)
                verticalLineToRelative(4.8676f)
                curveToRelative(0f, 0.972f, -0.8035f, 1.7594f, -1.7597f, 1.7594f)
                curveToRelative(-0.568f, 0f, -1.1352f, -0.286f, -1.4718f, -0.7659f)
                lineToRelative(-4.9713f, -7.1003f)
                curveToRelative(-0.4125f, -0.5896f, -1.0837f, -0.941f, -1.8103f, -0.941f)
                curveToRelative(-1.1334f, 0f, -2.1533f, 0.9635f, -2.1533f, 2.153f)
                verticalLineToRelative(4.8957f)
                curveToRelative(0f, 0.972f, -0.7969f, 1.7594f, -1.7596f, 1.7594f)
                curveToRelative(-0.57f, 0f, -1.1363f, -0.286f, -1.4728f, -0.7658f)
                lineTo(0.4076f, 5.1598f)
                curveTo(0.2822f, 4.9798f, 0f, 5.0688f, 0f, 5.2882f)
                verticalLineToRelative(4.2452f)
                curveToRelative(0f, 0.2147f, 0.0656f, 0.4228f, 0.1884f, 0.599f)
                lineToRelative(5.4748f, 7.8183f)
                curveToRelative(0.3234f, 0.462f, 0.8006f, 0.8052f, 1.3509f, 0.9298f)
                curveToRelative(1.3771f, 0.313f, 2.6446f, -0.747f, 2.6446f, -2.0977f)
                verticalLineToRelative(-4.893f)
                curveToRelative(0f, -0.972f, 0.7875f, -1.7593f, 1.7596f, -1.7593f)
                horizontalLineToRelative(0.003f)
                arcToRelative(1.798f, 1.798f, 0f, false, true, 1.4718f, 0.7658f)
                lineToRelative(4.9723f, 7.0994f)
                curveToRelative(0.4135f, 0.5905f, 1.05f, 0.941f, 1.8093f, 0.941f)
                curveToRelative(1.1587f, 0f, 2.1515f, -0.9645f, 2.1515f, -2.153f)
                verticalLineToRelative(-4.8948f)
                curveToRelative(0f, -0.972f, 0.7875f, -1.7594f, 1.7596f, -1.7594f)
                horizontalLineToRelative(0.194f)
                arcToRelative(0.22f, 0.22f, 0f, false, false, 0.2204f, -0.2202f)
                verticalLineToRelative(-4.622f)
                arcToRelative(0.22f, 0.22f, 0f, false, false, -0.2203f, -0.2203f)
                close()
            }
        }.build()
        return _Windsurf!!
    }

@Suppress("ObjectPropertyName")
private var _Windsurf: ImageVector? = null
